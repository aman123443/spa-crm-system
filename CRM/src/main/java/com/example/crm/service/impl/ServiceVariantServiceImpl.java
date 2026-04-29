package com.example.crm.service.impl;

import com.example.crm.entity.ServiceVariant;
import com.example.crm.entity.SpaService;
import com.example.crm.entity.dtos.servicevariant.ServiceVariantDto;
import com.example.crm.mappers.ServiceVariantMapper;
import com.example.crm.repository.ServiceVariantRepository;
import com.example.crm.repository.SpaServiceRepository;
import com.example.crm.service.ServiceVariantService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ServiceVariantServiceImpl implements ServiceVariantService {

    private final ServiceVariantRepository variantRepository;
    private final SpaServiceRepository spaServiceRepository;
    private final ServiceVariantMapper variantMapper;

    @Override
    public ServiceVariantDto.Response createVariant(ServiceVariantDto.CreateRequest request) {

        SpaService spaService = spaServiceRepository.findById(request.getSpaServiceId())
                .orElseThrow(() ->
                        new EntityNotFoundException("SpaService not found with id: " + request.getSpaServiceId())
                );

        ServiceVariant variant = variantMapper.toEntity(request);
        variant.setSpaService(spaService);
        variant.setIsActive(true);

        return variantMapper.toResponse(variantRepository.save(variant));
    }

    @Override
    public ServiceVariantDto.Response updateVariant(ServiceVariantDto.UpdateRequest request) {

        ServiceVariant variant = findById(request.getId());

        // update spa service if provided
        if (request.getSpaServiceId() != null) {
            SpaService spaService = spaServiceRepository.findById(request.getSpaServiceId())
                    .orElseThrow(() ->
                            new EntityNotFoundException("SpaService not found with id: " + request.getSpaServiceId())
                    );
            variant.setSpaService(spaService);
        }

        variantMapper.updateEntity(request, variant);

        return variantMapper.toResponse(variantRepository.save(variant));
    }

    @Override
    @Transactional(readOnly = true)
    public ServiceVariantDto.Response getVariantById(UUID id) {
        return variantMapper.toResponse(findById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ServiceVariantDto.Response> getVariantsBySpaService(UUID spaServiceId) {

        return variantRepository.findBySpaServiceIdAndIsActive(spaServiceId, true)
                .stream()
                .map(variantMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteVariant(UUID id) {

        ServiceVariant variant = findById(id);
        variant.setIsActive(false); // soft delete

        variantRepository.save(variant);
    }

    // 🔒 reusable method
    private ServiceVariant findById(UUID id) {
        return variantRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("ServiceVariant not found with id: " + id)
                );
    }
}