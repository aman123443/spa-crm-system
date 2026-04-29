package com.example.crm.mappers;

import com.example.crm.entity.Billing;
import com.example.crm.entity.dtos.billing.BillingDto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class BillingMapper {

    public BillingDto.Response toResponse(Billing b) {
        if (b == null) return null;

        return BillingDto.Response.builder()
                .id(b.getId())
                .customerId(b.getCustomer().getId())
                .customerName(b.getCustomer().getName())
                .amount(b.getAmount())
                .discount(b.getDiscount())
                .finalAmount(b.getFinalAmount())
                .paymentMode(b.getPaymentMode())
                .paymentStatus(b.getPaymentStatus())
                .billingDate(b.getBillingDate())
                .build();
    }

    public Billing toEntity(BillingDto.CreateRequest req) {
        if (req == null) return null;

        BigDecimal discount = req.getDiscount() == null ? BigDecimal.ZERO : req.getDiscount();

        return Billing.builder()
                .amount(req.getAmount())
                .discount(discount)
                .finalAmount(req.getAmount().subtract(discount))
                .paymentMode(req.getPaymentMode())
                .paymentStatus(req.getStatus())
                .billingDate(LocalDate.now())

                .build();
    }

    public void updateEntity(BillingDto.UpdatePaymentRequest req, Billing b) {
        if (req == null || b == null) return;

        if (req.getPaymentMode() != null)
            b.setPaymentMode(req.getPaymentMode());

        if (req.getPaymentStatus() != null)
            b.setPaymentStatus(req.getPaymentStatus());

        if (req.getAmount() != null)
            b.setAmount(req.getAmount());

        if (req.getDiscount() != null)
            b.setDiscount(req.getDiscount());

        BigDecimal discount = b.getDiscount() == null ? BigDecimal.ZERO : b.getDiscount();
        b.setFinalAmount(b.getAmount().subtract(discount));

        b.setUpdatedAt(LocalDateTime.now());
    }
}