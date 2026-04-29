package com.example.crm.service.impl;

import com.example.crm.entity.*;
import com.example.crm.entity.dtos.billing.BillingDto;
import com.example.crm.mappers.BillingMapper;
import com.example.crm.repository.*;
import com.example.crm.service.BillingService;
import com.example.crm.service.NotificationService;
import com.example.crm.service.WhatsAppService;
import com.example.crm.util.enums.NotificationType;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;

@Slf4j

@Service
@RequiredArgsConstructor
@Transactional
public class BillingServiceImpl implements BillingService {

    private final BillingRepository billingRepository;
    private final CustomerRepository customerRepository;
    private final AppointmentRepository appointmentRepository;
    private final BillingMapper billingMapper;
    private final WhatsAppService whatsAppService;
    private final NotificationService notificationService;
    @Override
    public BillingDto.Response createBilling(BillingDto.CreateRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Customer not found: " + request.getCustomerId())
                );

        Billing billing = billingMapper.toEntity(request);
        billing.setCustomer(customer);
        billing.setBillingDate(LocalDate.now());

        if (request.getAppointmentId() != null) {
            Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                    .orElseThrow(() ->
                            new EntityNotFoundException("Appointment not found: " + request.getAppointmentId())
                    );
            billing.setAppointment(appointment);
        }

        BigDecimal discount = request.getDiscount() != null ? request.getDiscount() : BigDecimal.ZERO;
        billing.setDiscount(discount);
        billing.setFinalAmount(request.getAmount().subtract(discount));

        // ✅ SAVE
        Billing saved = billingRepository.save(billing);

        // ✅ WHATSAPP (Payment Confirmation)
        try {
            String mobile = WhatsAppService.formatIndianMobile(customer.getMobile());

            whatsAppService.sendPaymentConfirmation(
                    mobile,
                    customer.getName(),
                    saved.getFinalAmount(),
                    saved.getPaymentMode().name(),
                    saved.getId().toString().substring(0, 8).toUpperCase()
            );

        } catch (Exception e) {
            log.warn("Payment WhatsApp not sent: {}", e.getMessage());
        }

        // ✅ NOTIFICATION
        notificationService.saveNotification(
                customer.getId().toString(),
                "Payment of Rs." + saved.getFinalAmount() + " received via " +
                        saved.getPaymentMode(),
                NotificationType.PAYMENT_RECEIVED,
                saved.getId()
        );

        return billingMapper.toResponse(saved);
    }

    // ✅ UPDATE PAYMENT
    @Override
    public BillingDto.Response updatePayment(BillingDto.UpdatePaymentRequest request) {

        Billing billing = findById(request.getId());

        billingMapper.updateEntity(request, billing);

        BigDecimal amount = billing.getAmount();
        BigDecimal discount = billing.getDiscount() != null ? billing.getDiscount() : BigDecimal.ZERO;

        billing.setFinalAmount(amount.subtract(discount));

        return billingMapper.toResponse(billingRepository.save(billing));
    }

    // ✅ GET BY ID
    @Override
    @Transactional(readOnly = true)
    public BillingDto.Response getBillingById(UUID id) {
        return billingMapper.toResponse(findById(id));
    }

    // ✅ GET ALL
    @Override
    @Transactional(readOnly = true)
    public List<BillingDto.Response> getAllBillings() {
        return billingRepository.findAll()
                .stream()
                .map(billingMapper::toResponse)
                .toList();
    }

    // ✅ BY CUSTOMER
    @Override
    @Transactional(readOnly = true)
    public List<BillingDto.Response> getBillingsByCustomerId(UUID customerId) {
        return billingRepository.findByCustomerId(customerId)
                .stream()
                .map(billingMapper::toResponse)
                .toList();
    }

    // ✅ TODAY REVENUE
    @Override
    @Transactional(readOnly = true)
    public BillingDto.RevenueResponse getTodayRevenue() {

        BigDecimal revenue = billingRepository.getRevenueByDate(LocalDate.now());

        return BillingDto.RevenueResponse.builder()
                .totalRevenue(revenue != null ? revenue : BigDecimal.ZERO)
                .date(LocalDate.now())
                .build();
    }

    // ✅ TOTAL REVENUE
    @Override
    @Transactional(readOnly = true)
    public BillingDto.RevenueResponse getTotalRevenue() {

        BigDecimal revenue = billingRepository.getTotalRevenue();

        return BillingDto.RevenueResponse.builder()
                .totalRevenue(revenue != null ? revenue : BigDecimal.ZERO)
                .build();
    }

    // 🔒 COMMON
    private Billing findById(UUID id) {
        return billingRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Billing not found with id: " + id)
                );
    }
}