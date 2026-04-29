package com.example.crm.entity.dtos.employee;



import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class EmployeeDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CreateRequest {

        @NotBlank(message = "Name is required")
        private String name;

        @NotBlank(message = "Mobile is required")
        @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10-digit mobile number")
        private String mobile;

        @Email(message = "Enter a valid email")
        private String email;

        private String designation;

        private LocalDate joiningDate;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UpdateRequest {

        @NotNull(message = "ID is required")
        private UUID id;

        private String name;

        @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10-digit mobile number")
        private String mobile;

        @Email(message = "Enter a valid email")
        private String email;

        private String designation;

        private LocalDate joiningDate;

        private Boolean isActive;

        private Boolean isAvailable;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {

        private UUID id;
        private String name;
        private String mobile;
        private String email;
        private String designation;
        private LocalDate joiningDate;
        private Boolean isActive;
        private Boolean isAvailable;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}