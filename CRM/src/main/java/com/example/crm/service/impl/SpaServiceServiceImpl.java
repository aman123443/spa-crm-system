package com.example.crm.service.impl;

import com.example.crm.entity.SpaService;
import com.example.crm.entity.dtos.spaservice.SpaServiceDto;
import com.example.crm.mappers.SpaServiceMapper;
import com.example.crm.repository.SpaServiceRepository;
import com.example.crm.service.SpaServiceService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class SpaServiceServiceImpl implements SpaServiceService {

    private final SpaServiceRepository spaServiceRepository;
    private final SpaServiceMapper spaServiceMapper;

    @Override
    public SpaServiceDto.Response createSpaService(SpaServiceDto.CreateRequest request) {

        SpaService service = spaServiceMapper.toEntity(request);
        service.setIsActive(true);

        SpaService saved = spaServiceRepository.saveAndFlush(service); // ✅ FIX

        return spaServiceMapper.toResponse(saved);
    }

    @Override
    public SpaServiceDto.Response updateSpaService(SpaServiceDto.UpdateRequest request) {

        SpaService service = findById(request.getId());

        spaServiceMapper.updateEntity(request, service);

        SpaService updated = spaServiceRepository.saveAndFlush(service); // ✅ FIX

        return spaServiceMapper.toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public SpaServiceDto.Response getSpaServiceById(UUID id) {
        return spaServiceMapper.toResponse(findById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SpaServiceDto.Response> getAllSpaServices() {

        return spaServiceRepository.findAll()
                .stream()
                .map(spaServiceMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<SpaServiceDto.Response> getActiveSpaServices() {

        return spaServiceRepository.findByIsActive(true)
                .stream()
                .map(spaServiceMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteSpaService(UUID id) {

        SpaService service = findById(id);

        service.setIsActive(false);

        spaServiceRepository.saveAndFlush(service); // ✅ FIX
    }

    // 🔒 reusable method
    private SpaService findById(UUID id) {

        return spaServiceRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("SpaService not found with id: " + id)
                );
    }
}