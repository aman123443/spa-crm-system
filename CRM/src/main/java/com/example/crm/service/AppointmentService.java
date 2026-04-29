package com.example.crm.service;



import com.example.crm.entity.dtos.appointment.AppointmentDto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface AppointmentService {

    AppointmentDto.Response createAppointment(AppointmentDto.CreateRequest request);

    AppointmentDto.Response updateAppointment(AppointmentDto.UpdateRequest request);

    AppointmentDto.Response assignEmployee(AppointmentDto.AssignEmployeeRequest request);

    AppointmentDto.Response getAppointmentById(UUID id);

    List<AppointmentDto.Response> getAllAppointments();

    List<AppointmentDto.Response> getAppointmentsByDate(LocalDate date);

    List<AppointmentDto.Response> getAppointmentsByEmployee(UUID employeeId);

    long getDailyAppointmentCount();

    List<AppointmentDto.Response> searchAppointments(AppointmentDto.SearchRequest request);

    void deleteAppointment(UUID id);
}