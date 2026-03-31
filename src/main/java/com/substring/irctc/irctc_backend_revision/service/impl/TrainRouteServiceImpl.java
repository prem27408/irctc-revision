package com.substring.irctc.irctc_backend_revision.service.impl;

import com.substring.irctc.irctc_backend_revision.dto.TrainRouteDto;
import com.substring.irctc.irctc_backend_revision.entity.Station;
import com.substring.irctc.irctc_backend_revision.entity.Train;
import com.substring.irctc.irctc_backend_revision.entity.TrainRoute;
import com.substring.irctc.irctc_backend_revision.exceptions.ResourceNotFoundException;
import com.substring.irctc.irctc_backend_revision.repositories.StationRespository;
import com.substring.irctc.irctc_backend_revision.repositories.TrainRepository;
import com.substring.irctc.irctc_backend_revision.repositories.TrainRouteRepository;
import com.substring.irctc.irctc_backend_revision.service.TrainRouteService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainRouteServiceImpl implements TrainRouteService {

    private TrainRouteRepository trainRouteRepository;
    private StationRespository stationRespository;
    private TrainRepository trainRepository;
    private ModelMapper modelMapper;

    public TrainRouteServiceImpl(ModelMapper modelMapper, StationRespository stationRespository, TrainRepository trainRepository, TrainRouteRepository trainRouteRepository) {
        this.modelMapper = modelMapper;
        this.stationRespository = stationRespository;
        this.trainRepository = trainRepository;
        this.trainRouteRepository = trainRouteRepository;
    }

    @Override
    public TrainRouteDto addRoute(TrainRouteDto dto) {

        Train train = trainRepository.findById(dto.getTrain().getId()).orElseThrow(() -> new ResourceNotFoundException("train number not found with id:" + dto.getTrain().getId()));
        Station station = stationRespository.findById(dto.getStation().getId()).orElseThrow(() -> new ResourceNotFoundException("station not found with id:" + dto.getStation().getId()));

        TrainRoute trainRoute = modelMapper.map(dto, TrainRoute.class);
        trainRoute.setTrain(train);
        trainRoute.setStation(station);
        TrainRoute savedTrainRoute = trainRouteRepository.save(trainRoute);
        return modelMapper.map(savedTrainRoute, TrainRouteDto.class);
    }

    @Override
    public List<TrainRouteDto> getRouteByTrain(Long trainId) {
        Train train = trainRepository.findById(trainId).orElseThrow(() -> new ResourceNotFoundException("train number not found with id:" + trainId));
        List<TrainRoute> trainRoutes = trainRouteRepository.findByTrainId(trainId);
        return trainRoutes.stream().map(trainRoute->modelMapper.map(trainRoute, TrainRouteDto.class)).toList();
    }

    @Override
    public TrainRouteDto updateRoute(Long id, TrainRouteDto dto) {
        Train train = trainRepository.findById(dto.getTrain().getId()).orElseThrow(() -> new ResourceNotFoundException("train number not found with id:" + dto.getTrain().getId()));
        Station station = stationRespository.findById(dto.getStation().getId()).orElseThrow(() -> new ResourceNotFoundException("station not found with id:" + dto.getStation().getId()));
        TrainRoute trainRoute = trainRouteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Train Route not found with id:" + id));
        trainRoute.setStation(station);
        trainRoute.setTrain(train);
        trainRoute.setArrivalTime(dto.getArrivalTime());
        trainRoute.setDepartureTime(dto.getDepartureTime());
        trainRoute.setHaltMinutes(dto.getHaltMinutes());
        trainRoute.setDistanceFromSource(dto.getDistanceFromSource());

        TrainRoute savedTrainRoute = trainRouteRepository.save(trainRoute);
        return modelMapper.map(savedTrainRoute, TrainRouteDto.class);
    }

    @Override
    public void delete(Long id) {
        TrainRoute trainRoute = trainRouteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Train Route not found with id:" + id));
        trainRouteRepository.delete(trainRoute);

    }
}
