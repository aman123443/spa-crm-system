package com.example.crm.service.impl;

import com.example.crm.service.WhatsAppService;
import com.twilio.Twilio;
import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Service
@Slf4j
public class WhatsAppServiceImpl implements WhatsAppService {

    @Value("${twilio.account.sid}")
    private String accountSid;          // ← ADD THIS

    @Value("${twilio.auth.token}")
    private String authToken;           // ← ADD THIS

    @Value("${twilio.whatsapp.from}")
    private String fromNumber;

    @PostConstruct                      // ← ADD THIS BLOCK
    public void init() {
        Twilio.init(accountSid, authToken);
        log.info("Twilio initialized");
    }




    private static final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern("dd MMM yyyy");

    private static final DateTimeFormatter TIME_FMT =
            DateTimeFormatter.ofPattern("hh:mm a");

    @Override
    @Async
    public void sendMessage(String toMobile, String messageBody) {
        if (!isValidMobile(toMobile)) {
            log.warn("Invalid phone number: {}", toMobile);
            return;
        }

        try {
            Message.creator(
                    new PhoneNumber("whatsapp:" + toMobile),
                    new PhoneNumber(fromNumber),
                    messageBody
            ).create();

            log.info("WhatsApp sent to {}", toMobile);

        } catch (ApiException e) {
            log.error("Twilio error [{}]: {}", e.getCode(), e.getMessage());
        } catch (Exception e) {
            log.error("Unexpected error: {}", e.getMessage());
        }
    }

    @Override
    public void sendAppointmentConfirmation(String toMobile, String customerName,
                                            String serviceName, LocalDate date,
                                            LocalTime time, String employeeName) {

        String msg = String.format(
                "*Spa Appointment Confirmed!* \n\n" +
                        "Hello %s,\nService: %s\nDate: %s\nTime: %s\nTherapist: %s",
                customerName,
                serviceName,
                date.format(DATE_FMT),
                time.format(TIME_FMT),
                employeeName != null ? employeeName : "To be assigned"
        );

        sendMessage(toMobile, msg);
    }

    @Override
    public void sendAppointmentReminder(String toMobile, String customerName,
                                        String serviceName, LocalDate date,
                                        LocalTime time) {

        String msg = String.format(
                "*Reminder*\nHello %s,\n%s on %s at %s",
                customerName,
                serviceName,
                date.format(DATE_FMT),
                time.format(TIME_FMT)
        );

        sendMessage(toMobile, msg);
    }

    @Override
    public void sendPaymentConfirmation(String toMobile, String customerName,
                                        BigDecimal amount, String paymentMode,
                                        String invoiceId) {

        String msg = String.format(
                "*Payment Confirmed*\n%s\nAmount: %.2f\nMode: %s\nInvoice: %s",
                customerName,
                amount,
                paymentMode,
                invoiceId
        );

        sendMessage(toMobile, msg);
    }

    @Override
    public void sendEmployeeAssignmentNotification(String toMobile,
                                                   String employeeName,
                                                   String customerName,
                                                   String serviceName,
                                                   LocalDate date,
                                                   LocalTime time) {

        String msg = String.format(
                "*New Assignment*\n%s → %s (%s on %s at %s)",
                employeeName,
                customerName,
                serviceName,
                date.format(DATE_FMT),
                time.format(TIME_FMT)
        );

        sendMessage(toMobile, msg);
    }

    // Private helper
    private boolean isValidMobile(String mobile) {
        return mobile != null && mobile.matches("^\\+91[6-9]\\d{9}$");
    }
}