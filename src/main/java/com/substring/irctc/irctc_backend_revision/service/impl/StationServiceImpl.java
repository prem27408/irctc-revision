package com.substring.irctc.irctc_backend_revision.service.impl;

import com.substring.irctc.irctc_backend_revision.dto.PagedResponse;
import com.substring.irctc.irctc_backend_revision.dto.StationDto;
import com.substring.irctc.irctc_backend_revision.entity.Station;
import com.substring.irctc.irctc_backend_revision.exceptions.ResourceNotFoundException;
import com.substring.irctc.irctc_backend_revision.repositories.StationRespository;
import com.substring.irctc.irctc_backend_revision.service.StationService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class StationServiceImpl implements StationService {

    private StationRespository stationRespository;
    private ModelMapper modelMapper;

    public StationServiceImpl(ModelMapper modelMapper, StationRespository stationRespository) {
        this.modelMapper = modelMapper;
        this.stationRespository = stationRespository;
    }

    @Override
    public StationDto createStation(StationDto stationDto) {
        Station station = modelMapper.map(stationDto, Station.class);
        Station savedStation = stationRespository.save(station);
        return modelMapper.map(savedStation,StationDto.class);
    }

    @Override
    public PagedResponse<StationDto> getAllStations(int page, int size, String sortBy, String sortDir) {
        Sort sort=sortDir.trim().equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable= PageRequest.of(page,size,sort);
        Page<Station> stations = stationRespository.findAll(pageable);
        Page<StationDto> stationDtoPage = stations.map(station -> modelMapper.map(station, StationDto.class));
        return PagedResponse.fromPage(stationDtoPage);
    }

    @Override
    public StationDto getById(Long id) {
        Station station = stationRespository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Station id not found:" + id));
        return modelMapper.map(station, StationDto.class);
    }

    @Override
    public StationDto update(Long id, StationDto stationDto) {
        Station station = stationRespository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Station id not found:" + id));
        //update
        station.setName(station.getName());
        station.setCity(station.getCity());
        station.setCode(station.getCode());
        station.setState(station.getState());

        Station savedStation = stationRespository.save(station);
        return modelMapper.map(savedStation, StationDto.class);
    }

    @Override
    public void delete(Long id) {
        Station station = stationRespository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Station id not found:" + id));
        stationRespository.delete(station);
    }
}
