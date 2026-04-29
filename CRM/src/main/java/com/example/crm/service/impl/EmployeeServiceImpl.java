package com.example.crm.service.impl;


import com.example.crm.entity.Employee;
import com.example.crm.entity.dtos.employee.EmployeeDto;
import com.example.crm.mappers.EmployeeMapper;
import com.example.crm.repository.EmployeeRepository;
import com.example.crm.service.EmployeeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeDto.Response createEmployee(EmployeeDto.CreateRequest request) {

        if (employeeRepository.existsByMobile(request.getMobile())) {
            throw new IllegalArgumentException(
                    "Employee already exists with mobile: " + request.getMobile()
            );
        }

        Employee employee = employeeMapper.toEntity(request);
        employee.setIsActive(true);

        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    public EmployeeDto.Response updateEmployee(EmployeeDto.UpdateRequest request) {

        Employee employee = findById(request.getId());

        employeeMapper.updateEntity(request, employee);

        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeDto.Response getEmployeeById(UUID id) {
        return employeeMapper.toResponse(findById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeDto.Response> getAllEmployees() {

        return employeeRepository.findByIsActive(true)
                .stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeDto.Response> getAllInactiveEmployees() {

        return employeeRepository.findByIsActive(false)
                .stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeDto.Response> getAllAvailableEmployees() {

        return employeeRepository.findByIsActiveAndIsAvailable(true, true)
                .stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeDto.Response> searchByNameOrMobile(String query) {

        return employeeRepository
                .findByNameContainingIgnoreCaseOrMobileContaining(query, query)
                .stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteEmployee(UUID id) {

        Employee employee = findById(id);
        employee.setIsActive(false); // soft delete

        employeeRepository.save(employee);
    }

    // 🔒 common method
    private Employee findById(UUID id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Employee not found with id: " + id)
                );
    }
}