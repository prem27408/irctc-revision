package com.substring.irctc.irctc_backend_revision.service.impl;

import com.substring.irctc.irctc_backend_revision.dto.TrainScheduleDto;
import com.substring.irctc.irctc_backend_revision.entity.Train;
import com.substring.irctc.irctc_backend_revision.entity.TrainSchedule;
import com.substring.irctc.irctc_backend_revision.exceptions.ResourceNotFoundException;
import com.substring.irctc.irctc_backend_revision.repositories.TrainRepository;
import com.substring.irctc.irctc_backend_revision.repositories.TrainScheduleRepository;
import com.substring.irctc.irctc_backend_revision.service.TrainScheduleService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainScheduleServiceImpl implements TrainScheduleService {

    private TrainScheduleRepository trainScheduleRepository;
    private TrainRepository trainRepository;
    private ModelMapper modelMapper;

    public TrainScheduleServiceImpl(ModelMapper modelMapper, TrainRepository trainRepository, TrainScheduleRepository trainScheduleRepository) {
        this.modelMapper = modelMapper;
        this.trainRepository = trainRepository;
        this.trainScheduleRepository = trainScheduleRepository;
    }

    @Override
    public TrainScheduleDto createSchedule(TrainScheduleDto trainScheduleDto) {
        Train train = trainRepository.findById(trainScheduleDto.getTrainId()).orElseThrow(() -> new ResourceNotFoundException("Train id not found:" + trainScheduleDto.getTrainId()));
        TrainSchedule trainSchedules = modelMapper.map(trainScheduleDto, TrainSchedule.class);
        trainSchedules.setTrain(train);
        TrainSchedule savedTrainSchedule = trainScheduleRepository.save(trainSchedules);
        return modelMapper.map(savedTrainSchedule,TrainScheduleDto.class);
    }

    @Override
    public List<TrainScheduleDto> getScheduleByTrainId(Long trainId) {
        List<TrainSchedule> trainSchedules = trainScheduleRepository.findByTrainId(trainId);
        return trainSchedules.stream().map(trainschedule->modelMapper.map(trainschedule, TrainScheduleDto.class)).toList();
    }

    @Override
    public void deleteTrainSchedule(Long trainScheduleId) {
        TrainSchedule trainSchedule = trainScheduleRepository.findById(trainScheduleId).orElseThrow(() -> new ResourceNotFoundException("Train Schedule not found with id:" + trainScheduleId));
        trainScheduleRepository.delete(trainSchedule);
    }

    @Override
    public TrainScheduleDto updateTrainSchedule(Long trainScheduleId, TrainScheduleDto trainScheduleDto) {
        TrainSchedule trainSchedule = trainScheduleRepository.findById(trainScheduleId).orElseThrow(() -> new ResourceNotFoundException("Train Schedule not found with id:" + trainScheduleId));
        Train train = trainRepository.findById(trainScheduleDto.getTrainId()).orElseThrow(() -> new ResourceNotFoundException("Train id not found:" + trainScheduleDto.getTrainId()));

        trainSchedule.setTrain(train);
        trainSchedule.setAvailableSeats(trainScheduleDto.getAvailableSeats());
        trainSchedule.setRunDate(trainScheduleDto.getRunDate());

        TrainSchedule savedTrainSchedule = trainScheduleRepository.save(trainSchedule);
        return modelMapper.map(savedTrainSchedule, TrainScheduleDto.class);
    }
}
