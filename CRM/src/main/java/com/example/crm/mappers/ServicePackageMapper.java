package com.example.crm.mappers;



import com.example.crm.entity.ServicePackage;
import com.example.crm.entity.dtos.servicepackage.ServicePackageDto;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Component
public class ServicePackageMapper {

    private final SpaServiceMapper spaServiceMapper;

    public ServicePackageMapper(SpaServiceMapper spaServiceMapper) {
        this.spaServiceMapper = spaServiceMapper;
    }

    public ServicePackageDto.Response toResponse(ServicePackage p) {
        if (p == null) return null;

        return ServicePackageDto.Response.builder()
                .id(p.getId())
                .name(p.getName())
                .spaServices(
                        p.getSpaServices().stream()
                                .map(spaServiceMapper::toResponse)
                                .collect(Collectors.toList())
                )
                .build();
    }

    public ServicePackage toEntity(ServicePackageDto.CreateRequest req) {
        if (req == null) return null;

        return ServicePackage.builder()
                .name(req.getName())
                .isActive(true)

                .build();
    }
    public void updateEntity(ServicePackageDto.UpdateRequest req, ServicePackage entity) {
        if (req == null || entity == null) return;

        if (req.getName() != null) {
            entity.setName(req.getName());
        }

        if (req.getIsActive() != null) {
            entity.setIsActive(req.getIsActive());
        }

        // ❗ Do NOT update spaServices here
        // handled in Service layer using fetchServices()
    }
}