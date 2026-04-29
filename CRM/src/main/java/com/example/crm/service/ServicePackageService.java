package com.example.crm.service;

import com.example.crm.entity.dtos.servicepackage.ServicePackageDto;

import java.util.List;
import java.util.UUID;

public interface ServicePackageService {

    ServicePackageDto.Response createServicePackage(ServicePackageDto.CreateRequest request);

    ServicePackageDto.Response updateServicePackage(ServicePackageDto.UpdateRequest request);

    ServicePackageDto.Response getServicePackageById(UUID id);

    List<ServicePackageDto.Response> getAllServicePackages();

    List<ServicePackageDto.Response> getActiveServicePackages();

    void deleteServicePackage(UUID id);
}