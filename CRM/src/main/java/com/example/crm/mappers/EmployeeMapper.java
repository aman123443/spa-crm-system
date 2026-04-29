package com.example.crm.mappers;

import com.example.crm.entity.Employee;
import com.example.crm.entity.dtos.employee.EmployeeDto;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    // ✅ RESPONSE
    public EmployeeDto.Response toResponse(Employee e) {
        if (e == null) return null;

        return EmployeeDto.Response.builder()
                .id(e.getId())
                .name(e.getName())
                .mobile(e.getMobile())
                .email(e.getEmail())                 // ✅ added
                .isActive(e.getIsActive())
                .isAvailable(e.getIsAvailable())
                .createdAt(e.getCreatedAt())         // ✅ important
                .updatedAt(e.getUpdatedAt())         // ✅ important
                .build();
    }

    // ✅ ENTITY (NO BUILDER)
    public Employee toEntity(EmployeeDto.CreateRequest req) {
        if (req == null) return null;

        Employee e = new Employee();

        e.setName(req.getName());
        e.setMobile(req.getMobile());
        e.setEmail(req.getEmail());   // ✅ added
        e.setIsActive(true);
        e.setIsAvailable(true);

        return e;
    }

    // ✅ UPDATE
    public void updateEntity(EmployeeDto.UpdateRequest req, Employee e) {
        if (req == null || e == null) return;

        if (req.getName() != null) e.setName(req.getName());
        if (req.getMobile() != null) e.setMobile(req.getMobile());
        if (req.getEmail() != null) e.setEmail(req.getEmail()); // ✅ added
        if (req.getIsAvailable() != null) e.setIsAvailable(req.getIsAvailable());
        if (req.getIsActive() != null) e.setIsActive(req.getIsActive());

        // ❌ remove this if using @UpdateTimestamp
        // e.setUpdatedAt(LocalDateTime.now());
    }
}