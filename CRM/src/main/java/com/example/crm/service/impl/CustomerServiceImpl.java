package com.example.crm.service.impl;



import com.example.crm.entity.dtos.customer.CustomerDto;
import com.example.crm.entity.Customer;
import com.example.crm.mappers.CustomerMapper;
import com.example.crm.repository.CustomerRepository;
import com.example.crm.service.CustomerService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerDto.Response createCustomer(CustomerDto.CreateRequest request) {

        if (customerRepository.existsByMobile(request.getMobile())) {
            throw new IllegalArgumentException(
                    "Customer already exists with mobile: " + request.getMobile()
            );
        }

        Customer customer = customerMapper.toEntity(request);
        customer.setIsActive(true);

        // ✅ IMPORTANT FIX
        Customer saved = customerRepository.saveAndFlush(customer);

        return customerMapper.toResponse(saved);
    }

    @Override
    public CustomerDto.Response updateCustomer(CustomerDto.UpdateRequest request) {

        Customer customer = findById(request.getId());

        customerMapper.updateEntity(request, customer);

        // ✅ use saveAndFlush
        Customer updated = customerRepository.saveAndFlush(customer);

        return customerMapper.toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerDto.Response getCustomerById(UUID id) {
        return customerMapper.toResponse(findById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerDto.Response> getAllCustomers() {

        return customerRepository.findByIsActive(true)
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerDto.Response> getAllInactiveCustomers() {

        return customerRepository.findByIsActive(false)
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerDto.Response> searchByNameOrMobile(String query) {

        return customerRepository
                .findByNameContainingIgnoreCaseOrMobileContaining(query, query)
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteCustomer(UUID id) {

        Customer customer = findById(id);

        customer.setIsActive(false); // ✅ soft delete

        customerRepository.save(customer);
    }

    // 🔒 Common method (clean reuse)
    private Customer findById(UUID id) {

        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Customer not found with id: " + id)
                );
    }
}