package com.example.crm.mappers;

import com.example.crm.entity.Customer;
import com.example.crm.entity.dtos.customer.CustomerDto;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CustomerMapper {

    public CustomerDto.Response toResponse(Customer c) {
        if (c == null) return null;

        return CustomerDto.Response.builder()
                .id(c.getId())
                .name(c.getName())
                .mobile(c.getMobile())
                .email(c.getEmail())
                .isActive(c.getIsActive())
                .createdAt(c.getCreatedAt())
                .updatedAt(c.getUpdatedAt())
                .build();
    }

    public Customer toEntity(CustomerDto.CreateRequest req) {
        if (req == null) return null;

        Customer c = new Customer();   // ✅ use constructor

        c.setName(req.getName());
        c.setMobile(req.getMobile());
        c.setEmail(req.getEmail());
        c.setAddress(req.getAddress());
        c.setDateOfBirth(req.getDateOfBirth());
        c.setGender(req.getGender());
        c.setIsActive(true);

        return c;
    }

    public void updateEntity(CustomerDto.UpdateRequest req, Customer c) {
        if (req == null || c == null) return;

        if (req.getName() != null) c.setName(req.getName());
        if (req.getMobile() != null) c.setMobile(req.getMobile());
        if (req.getEmail() != null) c.setEmail(req.getEmail());
        if (req.getIsActive() != null) c.setIsActive(req.getIsActive());

        c.setUpdatedAt(LocalDateTime.now());
    }
}