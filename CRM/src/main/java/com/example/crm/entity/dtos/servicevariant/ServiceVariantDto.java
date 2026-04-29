package com.example.crm.entity.dtos.servicevariant;



import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class ServiceVariantDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CreateRequest {

        @NotNull(message = "SpaService ID is required")
        private UUID spaServiceId;

        @NotBlank(message = "Variant name is required")
        private String variantName;

        private String description;

        @NotNull(message = "Duration is required")
        @Min(value = 1, message = "Duration must be at least 1 minute")
        private Integer durationMinutes;

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
        private BigDecimal price;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UpdateRequest {

        @NotNull(message = "ID is required")
        private UUID id;

        private UUID spaServiceId;
        private String variantName;
        private String description;

        @Min(value = 1)
        private Integer durationMinutes;

        @DecimalMin(value = "0.0", inclusive = false)
        private BigDecimal price;

        private Boolean isActive;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {

        private UUID id;
        private UUID spaServiceId;
        private String spaServiceName;
        private String variantName;
        private String description;
        private Integer durationMinutes;
        private BigDecimal price;
        private Boolean isActive;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}