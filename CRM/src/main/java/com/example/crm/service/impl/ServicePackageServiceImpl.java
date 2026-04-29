package com.example.crm.service.impl;

import com.example.crm.entity.ServicePackage;
import com.example.crm.entity.SpaService;
import com.example.crm.entity.dtos.servicepackage.ServicePackageDto;
import com.example.crm.mappers.ServicePackageMapper;
import com.example.crm.repository.ServicePackageRepository;
import com.example.crm.repository.SpaServiceRepository;
import com.example.crm.service.ServicePackageService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ServicePackageServiceImpl implements ServicePackageService {

    private final ServicePackageRepository packageRepository;
    private final SpaServiceRepository spaServiceRepository;
    private final ServicePackageMapper packageMapper;

    @Override
    public ServicePackageDto.Response createServicePackage(ServicePackageDto.CreateRequest request) {

        List<SpaService> services = fetchServices(request.getServiceIds());

        ServicePackage pkg = packageMapper.toEntity(request);
        pkg.setSpaServices(services);
        pkg.setIsActive(true);

        return packageMapper.toResponse(packageRepository.save(pkg));
    }

    @Override
    public ServicePackageDto.Response updateServicePackage(ServicePackageDto.UpdateRequest request) {

        ServicePackage pkg = findById(request.getId());

        if (request.getServiceIds() != null && !request.getServiceIds().isEmpty()) {
            pkg.setSpaServices(fetchServices(request.getServiceIds()));
        }

        packageMapper.updateEntity(request, pkg);

        return packageMapper.toResponse(packageRepository.save(pkg));
    }

    @Override
    @Transactional(readOnly = true)
    public ServicePackageDto.Response getServicePackageById(UUID id) {
        return packageMapper.toResponse(findById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ServicePackageDto.Response> getAllServicePackages() {

        return packageRepository.findAll()
                .stream()
                .map(packageMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ServicePackageDto.Response> getActiveServicePackages() {

        return packageRepository.findByIsActive(true)
                .stream()
                .map(packageMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteServicePackage(UUID id) {

        ServicePackage pkg = findById(id);
        pkg.setIsActive(false); // soft delete

        packageRepository.save(pkg);
    }

    // 🔒 reusable
    private ServicePackage findById(UUID id) {
        return packageRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("ServicePackage not found with id: " + id)
                );
    }

    private List<SpaService> fetchServices(List<UUID> ids) {
        return ids.stream()
                .map(id -> spaServiceRepository.findById(id)
                        .orElseThrow(() ->
                                new EntityNotFoundException("SpaService not found with id: " + id)
                        ))
                .toList();
    }
}