package com.substring.irctc.irctc_backend_revision.service;

import com.substring.irctc.irctc_backend_revision.dto.TrainRouteDto;

import java.util.List;

public interface TrainRouteService {

    TrainRouteDto addRoute(TrainRouteDto dto);

    //get train routes by train id
    List<TrainRouteDto> getRouteByTrain(Long trainId);
    TrainRouteDto updateRoute(Long id,TrainRouteDto dto);
    void delete(Long id);
}
