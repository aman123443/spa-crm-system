package com.example.crm.service;



import com.example.crm.entity.dtos.customer.CustomerDto;

import java.util.List;
import java.util.UUID;

public interface CustomerService {

    CustomerDto.Response createCustomer(CustomerDto.CreateRequest request);

    CustomerDto.Response updateCustomer(CustomerDto.UpdateRequest request);

    CustomerDto.Response getCustomerById(UUID id);

    List<CustomerDto.Response> getAllCustomers();

    List<CustomerDto.Response> getAllInactiveCustomers();

    List<CustomerDto.Response> searchByNameOrMobile(String query);

    void deleteCustomer(UUID id);
}