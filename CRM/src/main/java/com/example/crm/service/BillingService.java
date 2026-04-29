package com.example.crm.service;

import com.example.crm.entity.dtos.billing.BillingDto;

import java.util.List;
import java.util.UUID;

public interface BillingService {

    BillingDto.Response createBilling(BillingDto.CreateRequest request);

    BillingDto.Response updatePayment(BillingDto.UpdatePaymentRequest request);

    BillingDto.Response getBillingById(UUID id);

    List<BillingDto.Response> getAllBillings();

    List<BillingDto.Response> getBillingsByCustomerId(UUID customerId);

    BillingDto.RevenueResponse getTodayRevenue();

    BillingDto.RevenueResponse getTotalRevenue();
}