package com.substring.irctc.irctc_backend_revision.service;

import com.substring.irctc.irctc_backend_revision.dto.PagedResponse;
import com.substring.irctc.irctc_backend_revision.dto.StationDto;
import com.substring.irctc.irctc_backend_revision.dto.TrainDto;

import java.util.List;

public interface StationService {

    StationDto createStation(StationDto stationDto);

    PagedResponse<StationDto> getAllStations(int page, int size, String sortBy, String sortDir);

    StationDto getById(Long id);

    StationDto update(Long id, StationDto stationDto);

    void delete(Long id);
}
