package com.substring.irctc.irctc_backend_revision.service.impl;

import com.substring.irctc.irctc_backend_revision.dto.TrainScheduleDto;
import com.substring.irctc.irctc_backend_revision.dto.TrainSeatDto;
import com.substring.irctc.irctc_backend_revision.entity.TrainSchedule;
import com.substring.irctc.irctc_backend_revision.entity.TrainSeat;
import com.substring.irctc.irctc_backend_revision.exceptions.ResourceNotFoundException;
import com.substring.irctc.irctc_backend_revision.repositories.TrainScheduleRepository;
import com.substring.irctc.irctc_backend_revision.repositories.TrainSeatRepository;
import com.substring.irctc.irctc_backend_revision.service.TrainSeatService;
import jakarta.transaction.Transactional;
import lombok.Synchronized;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TrainSeatServiceImpl implements TrainSeatService {

    private TrainSeatRepository trainSeatRepository;
    private TrainScheduleRepository trainScheduleRepository;
    private ModelMapper modelMapper;

    public TrainSeatServiceImpl(ModelMapper modelMapper, TrainScheduleRepository trainScheduleRepository, TrainSeatRepository trainSeatRepository) {
        this.modelMapper = modelMapper;
        this.trainScheduleRepository = trainScheduleRepository;
        this.trainSeatRepository = trainSeatRepository;
    }

    @Override
    public TrainSeatDto createSeatInfo(TrainSeatDto trainSeatDto) {
        TrainSchedule trainSchedule=trainScheduleRepository.findById(trainSeatDto.getTrainScheduleId()).orElseThrow(()->new ResourceNotFoundException("Train schedule not found:"+trainSeatDto.getTrainScheduleId()));
        TrainSeat trainSeat = modelMapper.map(trainSeatDto, TrainSeat.class);
        trainSeat.setTrainSchedule(trainSchedule);
        TrainSeat savedTrainSeat = trainSeatRepository.save(trainSeat);
        return modelMapper.map(savedTrainSeat, TrainSeatDto.class);
    }

    @Override
    public List<TrainSeatDto> getSeatInfoByTrainScheduleId(Long scheduleId) {
        List<TrainSeat> trainSeats = trainSeatRepository.findByTrainScheduleId(scheduleId);
        return trainSeats.stream().map(trainSeat->modelMapper.map(trainSeats, TrainSeatDto.class)).toList();
    }

    @Override
    public void deleteSeatInfo(Long seatId) {
        TrainSeat trainSeat = trainSeatRepository.findById(seatId).orElseThrow(() -> new ResourceNotFoundException("Seat id not correct:" + seatId));
         trainSeatRepository.delete(trainSeat);
    }

    @Override
    public TrainSeatDto updateSeatInfo(Long seatId, TrainSeatDto trainSeatDto) {
        TrainSeat trainSeat = trainSeatRepository.findById(seatId).orElseThrow(() -> new ResourceNotFoundException("Seat id not correct:" + seatId));
        TrainSchedule trainSchedule=trainScheduleRepository.findById(trainSeatDto.getTrainScheduleId()).orElseThrow(()->new ResourceNotFoundException("Train schedule not found:"+trainSeatDto.getTrainScheduleId()));

        trainSeat.setTrainSchedule(trainSchedule);
        trainSeat.setCoachType(trainSeatDto.getCoachType());
        trainSeat.setAvailableSeats(trainSeat.getAvailableSeats());
        trainSeat.setPrice(trainSeatDto.getPrice());
        trainSeat.setTotalSeats(trainSeat.getTotalSeats());
        trainSeat.setSeatNumberToAssign(trainSeat.getSeatNumberToAssign());
        trainSeat.setTrainSeatOrder(trainSeatDto.getTrainSeatOrder());

        TrainSeat savedTrainSeat = trainSeatRepository.save(trainSeat);
        return modelMapper.map(savedTrainSeat, TrainSeatDto.class);
    }

    @Synchronized
    @Transactional
    public List<Integer> bookSeat(int seatToBook,Long seatId){

        TrainSeat trainSeat = trainSeatRepository.findById(seatId).orElseThrow(() -> new ResourceNotFoundException("seat not found:" + seatId));
        if(trainSeat.isSeatAvailable(seatToBook) ){

            trainSeat.setAvailableSeats(trainSeat.getAvailableSeats()-seatToBook);
            List<Integer> bookedSeats=new ArrayList<>();
            for(int i=1;i<=seatToBook;i++){
                bookedSeats.add(trainSeat.getSeatNumberToAssign());
                trainSeat.setSeatNumberToAssign(trainSeat.getSeatNumberToAssign()+1);
            }
            trainSeatRepository.save(trainSeat);
            return bookedSeats;

        }else {
            throw new IllegalStateException("No seats available in the coach");
        }
    }
}
