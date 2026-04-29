package com.example.crm.entity.dtos.spaservice;



import com.example.crm.entity.dtos.servicevariant.ServiceVariantDto;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.objenesis.instantiator.util.UnsafeUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class SpaServiceDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CreateRequest {

        @NotBlank(message = "Service name is required")
        private String name;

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

        private String name;
        private String description;

        @Min(value = 1, message = "Duration must be at least 1 minute")
        private Integer durationMinutes;

        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
        private BigDecimal price;

        private Boolean isActive;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {

        private UUID id;
        private String name;
        private String description;
        private Integer durationMinutes;
        private BigDecimal price;
        private Boolean isActive;
        private List<ServiceVariantDto.Response> variants;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}