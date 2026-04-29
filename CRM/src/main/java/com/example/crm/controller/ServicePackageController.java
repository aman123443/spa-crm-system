package com.example.crm.controller;

import com.example.crm.entity.dtos.servicepackage.ServicePackageDto;
import com.example.crm.payload.ApiResponse;
import com.example.crm.service.ServicePackageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/service-packages")
@RequiredArgsConstructor
public class ServicePackageController {

    private final ServicePackageService packageService;

    // ✅ CREATE
    @PostMapping
    public ApiResponse<ServicePackageDto.Response> create(
            @Valid @RequestBody ServicePackageDto.CreateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Package created",
                packageService.createServicePackage(request)
        );
    }

    // ✅ UPDATE
    @PutMapping
    public ApiResponse<ServicePackageDto.Response> update(
            @Valid @RequestBody ServicePackageDto.UpdateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Package updated",
                packageService.updateServicePackage(request)
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<ServicePackageDto.Response> getById(@PathVariable UUID id) {

        return new ApiResponse<>(
                "SUCCESS",
                "Package fetched",
                packageService.getServicePackageById(id)
        );
    }

    // ✅ GET ALL
    @GetMapping
    public ApiResponse<List<ServicePackageDto.Response>> getAll() {

        return new ApiResponse<>(
                "SUCCESS",
                "All packages",
                packageService.getAllServicePackages()
        );
    }

    // ✅ ACTIVE
    @GetMapping("/active")
    public ApiResponse<List<ServicePackageDto.Response>> getActive() {

        return new ApiResponse<>(
                "SUCCESS",
                "Active packages",
                packageService.getActiveServicePackages()
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable UUID id) {

        packageService.deleteServicePackage(id);

        return new ApiResponse<>(
                "SUCCESS",
                "Package deleted",
                null
        );
    }
}