package com.example.crm.controller;

import com.example.crm.entity.dtos.appointment.AppointmentDto;
import com.example.crm.payload.ApiResponse;
import com.example.crm.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    // ✅ CREATE
    @PostMapping
    public ApiResponse<AppointmentDto.Response> create(
            @Valid @RequestBody AppointmentDto.CreateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Appointment created",
                appointmentService.createAppointment(request)
        );
    }

    // ✅ UPDATE
    @PutMapping
    public ApiResponse<AppointmentDto.Response> update(
            @Valid @RequestBody AppointmentDto.UpdateRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Appointment updated",
                appointmentService.updateAppointment(request)
        );
    }

    // ✅ ASSIGN EMPLOYEE
    @PostMapping("/assign")
    public ApiResponse<AppointmentDto.Response> assignEmployee(
            @Valid @RequestBody AppointmentDto.AssignEmployeeRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Employee assigned",
                appointmentService.assignEmployee(request)
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<AppointmentDto.Response> getById(@PathVariable UUID id) {

        return new ApiResponse<>(
                "SUCCESS",
                "Appointment fetched",
                appointmentService.getAppointmentById(id)
        );
    }

    // ✅ GET ALL
    @GetMapping
    public ApiResponse<List<AppointmentDto.Response>> getAll() {

        return new ApiResponse<>(
                "SUCCESS",
                "All appointments",
                appointmentService.getAllAppointments()
        );
    }

    // ✅ BY DATE
    @GetMapping("/date")
    public ApiResponse<List<AppointmentDto.Response>> getByDate(
            @RequestParam LocalDate date) {

        return new ApiResponse<>(
                "SUCCESS",
                "Appointments by date",
                appointmentService.getAppointmentsByDate(date)
        );
    }

    // ✅ BY EMPLOYEE
    @GetMapping("/employee/{employeeId}")
    public ApiResponse<List<AppointmentDto.Response>> getByEmployee(
            @PathVariable UUID employeeId) {

        return new ApiResponse<>(
                "SUCCESS",
                "Appointments by employee",
                appointmentService.getAppointmentsByEmployee(employeeId)
        );
    }

    // ✅ SEARCH
    @PostMapping("/search")
    public ApiResponse<List<AppointmentDto.Response>> search(
            @RequestBody AppointmentDto.SearchRequest request) {

        return new ApiResponse<>(
                "SUCCESS",
                "Search result",
                appointmentService.searchAppointments(request)
        );
    }

    // ✅ COUNT
    @GetMapping("/count/today")
    public ApiResponse<Long> getTodayCount() {

        return new ApiResponse<>(
                "SUCCESS",
                "Today's appointment count",
                appointmentService.getDailyAppointmentCount()
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable UUID id) {

        appointmentService.deleteAppointment(id);

        return new ApiResponse<>(
                "SUCCESS",
                "Appointment deleted",
                null
        );
    }
}