package com.example.crm.entity;



import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "service_variants")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ServiceVariant extends BaseEntity {

    @Column(nullable = false)
    private String variantName;

    private String description;

    @Column(nullable = false)
    private Integer durationMinutes;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Builder.Default
    private Boolean isActive = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spa_service_id", nullable = false)
    private SpaService spaService;
}