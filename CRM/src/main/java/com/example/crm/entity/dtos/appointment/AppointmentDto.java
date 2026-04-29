package com.example.crm.entity.dtos.appointment;



import  com.example.crm.util.enums.AppointmentStatus;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;
@Data
@Builder
public class AppointmentDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CreateRequest {

        @NotNull(message = "Customer ID is required")
        private UUID customerId;
        private UUID employeeId;

        private UUID spaServiceId;
        private UUID serviceVariantId;
        private UUID servicePackageId;

        @NotNull(message = "Appointment date is required")
        @FutureOrPresent(message = "Appointment date cannot be in the past")
        private LocalDate appointmentDate;

        @NotNull(message = "Appointment time is required")
        private LocalTime appointmentTime;

        private String notes;
        private AppointmentStatus status;

    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UpdateRequest {

        @NotNull(message = "ID is required")
        private UUID id;

        private LocalDate appointmentDate;
        private LocalTime appointmentTime;
        private AppointmentStatus status;
        private String notes;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class AssignEmployeeRequest {

        @NotNull(message = "Appointment ID is required")
        private UUID appointmentId;

        @NotNull(message = "Employee ID is required")
        private UUID employeeId;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class SearchRequest {
        private LocalDate date;
        private UUID employeeId;
        private AppointmentStatus status;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {

        private UUID id;
        private UUID customerId;
        private String customerName;
        private String customerMobile;
        private UUID employeeId;
        private String employeeName;
        private UUID spaServiceId;
        private String spaServiceName;
        private UUID serviceVariantId;
        private String serviceVariantName;
        private UUID servicePackageId;
        private String servicePackageName;
        private LocalDate appointmentDate;
        private LocalTime appointmentTime;
        private AppointmentStatus status;
        private String notes;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;





    }
}