package com.example.crm.controller;

import com.example.crm.entity.dtos.billing.BillingDto;
import com.example.crm.payload.ApiResponse;
import com.example.crm.service.BillingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/billings")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    // ✅ CREATE BILLING
    @PostMapping
    public ApiResponse<BillingDto.Response> create(
            @Valid @RequestBody BillingDto.CreateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Billing created",
                billingService.createBilling(request)
        );
    }

    // ✅ UPDATE PAYMENT
    @PutMapping("/payment")
    public ApiResponse<BillingDto.Response> updatePayment(
            @Valid @RequestBody BillingDto.UpdatePaymentRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Payment updated",
                billingService.updatePayment(request)
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<BillingDto.Response> getById(@PathVariable UUID id) {

        return new ApiResponse<>(
                "SUCCESS",
                "Billing fetched",
                billingService.getBillingById(id)
        );
    }

    // ✅ GET ALL
    @GetMapping
    public ApiResponse<List<BillingDto.Response>> getAll() {

        return new ApiResponse<>(
                "SUCCESS",
                "All billings",
                billingService.getAllBillings()
        );
    }

    // ✅ BY CUSTOMER
    @GetMapping("/customer/{customerId}")
    public ApiResponse<List<BillingDto.Response>> getByCustomer(
            @PathVariable UUID customerId) {

        return new ApiResponse<>(
                "SUCCESS",
                "Customer billings",
                billingService.getBillingsByCustomerId(customerId)
        );
    }

    // ✅ TODAY REVENUE
    @GetMapping("/revenue/today")
    public ApiResponse<BillingDto.RevenueResponse> getTodayRevenue() {

        return new ApiResponse<>(
                "SUCCESS",
                "Today's revenue",
                billingService.getTodayRevenue()
        );
    }

    // ✅ TOTAL REVENUE
    @GetMapping("/revenue/total")
    public ApiResponse<BillingDto.RevenueResponse> getTotalRevenue() {

        return new ApiResponse<>(
                "SUCCESS",
                "Total revenue",
                billingService.getTotalRevenue()
        );
    }
}