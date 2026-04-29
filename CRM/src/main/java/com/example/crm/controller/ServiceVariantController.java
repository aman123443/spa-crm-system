package com.example.crm.controller;

import com.example.crm.entity.dtos.servicevariant.ServiceVariantDto;
import com.example.crm.payload.ApiResponse;
import com.example.crm.service.ServiceVariantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/service-variants")
@RequiredArgsConstructor
public class ServiceVariantController {

    private final ServiceVariantService variantService;

    // ✅ CREATE
    @PostMapping
    public ApiResponse<ServiceVariantDto.Response> create(
            @Valid @RequestBody ServiceVariantDto.CreateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Variant created",
                variantService.createVariant(request)
        );
    }

    // ✅ UPDATE
    @PutMapping
    public ApiResponse<ServiceVariantDto.Response> update(
            @Valid @RequestBody ServiceVariantDto.UpdateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Variant updated",
                variantService.updateVariant(request)
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<ServiceVariantDto.Response> getById(@PathVariable UUID id) {

        return new ApiResponse<>(
                "SUCCESS",
                "Variant fetched",
                variantService.getVariantById(id)
        );
    }

    // ✅ GET BY SPA SERVICE
    @GetMapping("/service/{spaServiceId}")
    public ApiResponse<List<ServiceVariantDto.Response>> getBySpaService(
            @PathVariable UUID spaServiceId) {

        return new ApiResponse<>(
                "SUCCESS",
                "Variants list",
                variantService.getVariantsBySpaService(spaServiceId)
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable UUID id) {

        variantService.deleteVariant(id);

        return new ApiResponse<>(
                "SUCCESS",
                "Variant deleted",
                null
        );
    }
}