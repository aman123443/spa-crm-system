package com.example.crm.service;

import com.example.crm.entity.dtos.spaservice.SpaServiceDto;

import java.util.List;
import java.util.UUID;

public interface SpaServiceService {

    SpaServiceDto.Response createSpaService(SpaServiceDto.CreateRequest request);

    SpaServiceDto.Response updateSpaService(SpaServiceDto.UpdateRequest request);

    SpaServiceDto.Response getSpaServiceById(UUID id);

    List<SpaServiceDto.Response> getAllSpaServices();

    List<SpaServiceDto.Response> getActiveSpaServices();

    void deleteSpaService(UUID id);
}