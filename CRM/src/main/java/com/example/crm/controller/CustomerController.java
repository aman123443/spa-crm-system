package com.example.crm.controller;

import com.example.crm.entity.dtos.customer.CustomerDto;
import com.example.crm.payload.ApiResponse;
import com.example.crm.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    // ✅ CREATE
    @PostMapping
    public ApiResponse<CustomerDto.Response> createCustomer(
            @Valid @RequestBody CustomerDto.CreateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Customer created successfully",
                customerService.createCustomer(request)
        );
    }

    // ✅ UPDATE
    @PutMapping
    public ApiResponse<CustomerDto.Response> updateCustomer(
            @Valid @RequestBody CustomerDto.UpdateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Customer updated successfully",
                customerService.updateCustomer(request)
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<CustomerDto.Response> getCustomerById(@PathVariable UUID id) {

        return new ApiResponse<>(
                "SUCCESS",
                "Customer fetched",
                customerService.getCustomerById(id)
        );
    }

    // ✅ GET ALL
    @GetMapping
    public ApiResponse<List<CustomerDto.Response>> getAllCustomers() {

        return new ApiResponse<>(
                "SUCCESS",
                "All customers",
                customerService.getAllCustomers()
        );
    }

    // ✅ INACTIVE
    @GetMapping("/inactive")
    public ApiResponse<List<CustomerDto.Response>> getInactiveCustomers() {

        return new ApiResponse<>(
                "SUCCESS",
                "Inactive customers",
                customerService.getAllInactiveCustomers()
        );
    }

    // ✅ SEARCH
    @GetMapping("/search")
    public ApiResponse<List<CustomerDto.Response>> search(
            @RequestParam String query) {

        return new ApiResponse<>(
                "SUCCESS",
                "Search result",
                customerService.searchByNameOrMobile(query)
        );
    }



    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCustomer(@PathVariable UUID id) {

        customerService.deleteCustomer(id);

        return new ApiResponse<>(
                "SUCCESS",
                "Customer deleted",
                null
        );
    }
}