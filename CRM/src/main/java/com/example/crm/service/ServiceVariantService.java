package com.example.crm.service;

import com.example.crm.entity.dtos.servicevariant.ServiceVariantDto;

import java.util.List;
import java.util.UUID;

public interface ServiceVariantService {

    ServiceVariantDto.Response createVariant(ServiceVariantDto.CreateRequest request);

    ServiceVariantDto.Response updateVariant(ServiceVariantDto.UpdateRequest request);

    ServiceVariantDto.Response getVariantById(UUID id);

    List<ServiceVariantDto.Response> getVariantsBySpaService(UUID spaServiceId);

    void deleteVariant(UUID id);
}