package com.example.crm.entity.dtos.servicepackage;


import com.example.crm.entity.dtos.spaservice.SpaServiceDto;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class ServicePackageDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CreateRequest {

        @NotBlank(message = "Package name is required")
        private String name;

        private String description;

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
        private BigDecimal price;

        @NotNull(message = "Validity days is required")
        @Min(value = 1, message = "Validity must be at least 1 day")
        private Integer validityDays;

        @NotEmpty(message = "At least one service must be selected")
        private List<UUID> serviceIds;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UpdateRequest {

        @NotNull(message = "ID is required")
        private UUID id;

        private String name;
        private String description;

        @DecimalMin(value = "0.0", inclusive = false)
        private BigDecimal price;

        @Min(value = 1)
        private Integer validityDays;

        private List<UUID> serviceIds;

        private Boolean isActive;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {

        private UUID id;
        private String name;
        private String description;
        private BigDecimal price;
        private Integer validityDays;
        private Boolean isActive;
        private List<SpaServiceDto.Response> spaServices;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}