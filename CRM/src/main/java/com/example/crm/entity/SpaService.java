package com.example.crm.entity;

import com.example.crm.entity.BaseEntity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "spa_services")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SpaService extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private Integer durationMinutes;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Builder.Default
    private Boolean isActive = true;

    @OneToMany(mappedBy = "spaService", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ServiceVariant> variants;

    @ManyToMany(mappedBy = "spaServices")
    private List<ServicePackage> servicePackages;
}