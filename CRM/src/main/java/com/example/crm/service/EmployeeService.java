package com.example.crm.service;



import com.example.crm.entity.dtos.employee.EmployeeDto;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {

    EmployeeDto.Response createEmployee(EmployeeDto.CreateRequest request);

    EmployeeDto.Response updateEmployee(EmployeeDto.UpdateRequest request);

    EmployeeDto.Response getEmployeeById(UUID id);

    List<EmployeeDto.Response> getAllEmployees();

    List<EmployeeDto.Response> getAllInactiveEmployees();

    List<EmployeeDto.Response> getAllAvailableEmployees();

    List<EmployeeDto.Response> searchByNameOrMobile(String query);

    void deleteEmployee(UUID id);
}