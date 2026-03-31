package com.substring.irctc.irctc_backend_revision.service;

import com.substring.irctc.irctc_backend_revision.dto.TrainSeatDto;

import java.util.List;

public interface TrainSeatService {

    TrainSeatDto createSeatInfo(TrainSeatDto trainSeatDto);
    List<TrainSeatDto> getSeatInfoByTrainScheduleId(Long scheduleId);
    void deleteSeatInfo(Long seatId);
    TrainSeatDto updateSeatInfo(Long seatid,TrainSeatDto trainSeatDto);
    public List<Integer> bookSeat(int seatToBook,Long seatId);
}
