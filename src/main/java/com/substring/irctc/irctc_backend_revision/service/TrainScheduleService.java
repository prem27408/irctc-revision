package com.substring.irctc.irctc_backend_revision.service;

import com.substring.irctc.irctc_backend_revision.dto.TrainScheduleDto;
import com.substring.irctc.irctc_backend_revision.entity.Train;

import java.util.List;

public interface TrainScheduleService {

    public TrainScheduleDto createSchedule(TrainScheduleDto trainScheduleDto);
    List<TrainScheduleDto> getScheduleByTrainId(Long trainId);
    void deleteTrainSchedule(Long trainScheduleId);
    TrainScheduleDto updateTrainSchedule(Long trainScheduleId,TrainScheduleDto trainScheduleDto);
}
