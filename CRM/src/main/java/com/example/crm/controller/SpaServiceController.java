package com.example.crm.controller;

import com.example.crm.entity.dtos.spaservice.SpaServiceDto;
import com.example.crm.payload.ApiResponse;
import com.example.crm.service.SpaServiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/spa-services")
@RequiredArgsConstructor
public class SpaServiceController {

    private final SpaServiceService spaServiceService;

    // ✅ CREATE
    @PostMapping
    public ApiResponse<SpaServiceDto.Response> create(
            @Valid @RequestBody SpaServiceDto.CreateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Spa service created",
                spaServiceService.createSpaService(request)
        );
    }

    // ✅ UPDATE
    @PutMapping
    public ApiResponse<SpaServiceDto.Response> update(
            @Valid @RequestBody SpaServiceDto.UpdateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Spa service updated",
                spaServiceService.updateSpaService(request)
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<SpaServiceDto.Response> getById(@PathVariable UUID id) {

        return new ApiResponse<>(
                "SUCCESS",
                "Spa service fetched",
                spaServiceService.getSpaServiceById(id)
        );
    }

    // ✅ GET ALL
    @GetMapping
    public ApiResponse<List<SpaServiceDto.Response>> getAll() {

        return new ApiResponse<>(
                "SUCCESS",
                "All spa services",
                spaServiceService.getAllSpaServices()
        );
    }

    // ✅ ACTIVE
    @GetMapping("/active")
    public ApiResponse<List<SpaServiceDto.Response>> getActive() {

        return new ApiResponse<>(
                "SUCCESS",
                "Active spa services",
                spaServiceService.getActiveSpaServices()
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable UUID id) {

        spaServiceService.deleteSpaService(id);

        return new ApiResponse<>(
                "SUCCESS",
                "Spa service deleted",
                null
        );
    }
}