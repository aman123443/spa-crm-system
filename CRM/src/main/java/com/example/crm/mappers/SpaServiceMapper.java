package com.example.crm.mappers;

import com.example.crm.entity.SpaService;
import com.example.crm.entity.dtos.spaservice.SpaServiceDto;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.stream.Collectors;

@Component
public class SpaServiceMapper {

    private final ServiceVariantMapper variantMapper;

    public SpaServiceMapper(ServiceVariantMapper variantMapper) {
        this.variantMapper = variantMapper;
    }

    public SpaServiceDto.Response toResponse(SpaService s) {
        if (s == null) return null;

        return SpaServiceDto.Response.builder()
                .id(s.getId())
                .name(s.getName())
                .description(s.getDescription())
                .durationMinutes(s.getDurationMinutes()) // ✅ FIX
                .price(s.getPrice())                     // ✅ FIX
                .isActive(s.getIsActive())
                .variants(null) // or map if needed
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .build();
    }
    public SpaService toEntity(SpaServiceDto.CreateRequest req) {
        if (req == null) return null;

        SpaService s = new SpaService();

        s.setName(req.getName());
        s.setDescription(req.getDescription());
        s.setDurationMinutes(req.getDurationMinutes()); // ✅ FIX
        s.setPrice(req.getPrice());                     // ✅ FIX
        s.setIsActive(true);

        return s;
    }

    // ✅ UPDATE (SAFE)
    public void updateEntity(SpaServiceDto.UpdateRequest req, SpaService entity) {
        if (req == null || entity == null) return;

        if (req.getName() != null) {
            entity.setName(req.getName());
        }

        if (req.getDescription() != null) {
            entity.setDescription(req.getDescription());
        }

        if (req.getIsActive() != null) {
            entity.setIsActive(req.getIsActive());
        }
    }
}