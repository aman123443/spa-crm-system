package com.example.crm.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public interface WhatsAppService {

    // Core method
    void sendMessage(String toMobile, String messageBody);

    // Appointment
    void sendAppointmentConfirmation(String toMobile,
                                     String customerName,
                                     String serviceName,
                                     LocalDate date,
                                     LocalTime time,
                                     String employeeName);

    void sendAppointmentReminder(String toMobile,
                                 String customerName,
                                 String serviceName,
                                 LocalDate date,
                                 LocalTime time);

    // Billing
    void sendPaymentConfirmation(String toMobile,
                                 String customerName,
                                 BigDecimal amount,
                                 String paymentMode,
                                 String invoiceId);

    // Employee
    void sendEmployeeAssignmentNotification(String toMobile,
                                            String employeeName,
                                            String customerName,
                                            String serviceName,
                                            LocalDate date,
                                            LocalTime time);

    // Utility
    static String formatIndianMobile(String rawMobile) {
        if (rawMobile == null || rawMobile.isBlank()) return null;
        String digits = rawMobile.replaceAll("[^0-9]", "");
        if (digits.length() == 10) return "+91" + digits;
        if (digits.length() == 12 && digits.startsWith("91")) return "+" + digits;
        return rawMobile;
    }
}