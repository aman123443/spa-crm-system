package com.example.crm.controller;

import com.example.crm.entity.dtos.employee.EmployeeDto;
import com.example.crm.payload.ApiResponse;
import com.example.crm.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // ✅ CREATE
    @PostMapping
    public ApiResponse<EmployeeDto.Response> createEmployee(
            @Valid @RequestBody EmployeeDto.CreateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Employee created",
                employeeService.createEmployee(request)
        );
    }

    // ✅ UPDATE
    @PutMapping
    public ApiResponse<EmployeeDto.Response> updateEmployee(
            @Valid @RequestBody EmployeeDto.UpdateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Employee updated",
                employeeService.updateEmployee(request)
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<EmployeeDto.Response> getEmployeeById(@PathVariable UUID id) {

        return new ApiResponse<>(
                "SUCCESS",
                "Employee found",
                employeeService.getEmployeeById(id)
        );
    }

    // ✅ GET ALL
    @GetMapping
    public ApiResponse<List<EmployeeDto.Response>> getAllEmployees() {

        return new ApiResponse<>(
                "SUCCESS",
                "All employees",
                employeeService.getAllEmployees()
        );
    }

    // ✅ INACTIVE
    @GetMapping("/inactive")
    public ApiResponse<List<EmployeeDto.Response>> getInactiveEmployees() {

        return new ApiResponse<>(
                "SUCCESS",
                "Inactive employees",
                employeeService.getAllInactiveEmployees()
        );
    }

    // ✅ AVAILABLE
    @GetMapping("/available")
    public ApiResponse<List<EmployeeDto.Response>> getAvailableEmployees() {

        return new ApiResponse<>(
                "SUCCESS",
                "Available employees",
                employeeService.getAllAvailableEmployees()
        );
    }

    // ✅ SEARCH (FIXED)
    @GetMapping("/search")
    public ApiResponse<List<EmployeeDto.Response>> search(
            @RequestParam String query) {

        return new ApiResponse<>(
                "SUCCESS",
                "Search result",
                employeeService.searchByNameOrMobile(query)
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteEmployee(@PathVariable UUID id) {

        employeeService.deleteEmployee(id);

        return new ApiResponse<>(
                "SUCCESS",
                "Employee deleted",
                null
        );
    }
}