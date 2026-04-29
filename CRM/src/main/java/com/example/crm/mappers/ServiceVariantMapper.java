package com.example.crm.mappers;



import com.example.crm.entity.ServiceVariant;
import com.example.crm.entity.SpaService;
import com.example.crm.entity.dtos.servicevariant.ServiceVariantDto;
import com.example.crm.entity.dtos.spaservice.SpaServiceDto;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ServiceVariantMapper {

    public ServiceVariantDto.Response toResponse(ServiceVariant v) {
        if (v == null) return null;

        return ServiceVariantDto.Response.builder()
                .id(v.getId())
                .variantName(v.getVariantName())
                .price(v.getPrice())
                .spaServiceId(v.getSpaService().getId())
                .spaServiceName(v.getSpaService().getName())
                .build();
    }

    public ServiceVariant toEntity(ServiceVariantDto.CreateRequest req) {
        if (req == null) return null;

        return ServiceVariant.builder()
                .variantName(req.getVariantName())
                .price(req.getPrice())
                .isActive(true)

                .build();
    }
    public void updateEntity(ServiceVariantDto.UpdateRequest req, ServiceVariant entity) {
        if (req == null || entity == null) return;

        entity.setVariantName(req.getVariantName());
        entity.setDescription(req.getDescription());

        // optional: handle variants if needed
    }
}