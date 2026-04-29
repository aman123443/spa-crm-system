package com.example.crm.entity.dtos.billing;



import com.example.crm.util.enums.AppointmentStatus;
import com.example.crm.util.enums.PaymentMode;
import com.example.crm.util.enums.PaymentStatus;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class BillingDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CreateRequest {

        @NotNull(message = "Customer ID is required")
        private UUID customerId;

        private UUID appointmentId;

        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
        private BigDecimal amount;

        @Builder.Default
        @DecimalMin(value = "0.0", message = "Discount cannot be negative")
        private BigDecimal discount = BigDecimal.ZERO;

        @NotNull(message = "Payment mode is required")
        private PaymentMode paymentMode;
        private PaymentStatus status;

        private String notes;

    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UpdatePaymentRequest {

        @NotNull(message = "ID is required")
        private UUID id;

        private PaymentMode paymentMode;
        private PaymentStatus paymentStatus;

        @DecimalMin(value = "0.0", inclusive = false)
        private BigDecimal amount;

        @DecimalMin(value = "0.0")
        private BigDecimal discount;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {

        private UUID id;
        private UUID customerId;
        private String customerName;
        private UUID appointmentId;
        private BigDecimal amount;
        private BigDecimal discount;
        private BigDecimal finalAmount;
        private PaymentMode paymentMode;
        private PaymentStatus paymentStatus;
        private LocalDate billingDate;
        private String notes;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        public PaymentStatus getStatus() {
            return paymentStatus;
        }

        public void setStatus(PaymentStatus status) {
            this.paymentStatus = status;
        }
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class RevenueResponse {
        private BigDecimal totalRevenue;
        private LocalDate date;
    }
}