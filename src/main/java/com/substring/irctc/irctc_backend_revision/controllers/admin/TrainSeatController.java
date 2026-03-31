package com.substring.irctc.irctc_backend_revision.controllers.admin;

import com.substring.irctc.irctc_backend_revision.dto.TrainSeatDto;
import com.substring.irctc.irctc_backend_revision.entity.TrainSeat;
import com.substring.irctc.irctc_backend_revision.service.TrainSeatService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/train-seats")
public class TrainSeatController {

    private TrainSeatService trainSeatService;

    public TrainSeatController(TrainSeatService trainSeatService) {
        this.trainSeatService = trainSeatService;
    }

    @PostMapping
    public ResponseEntity<TrainSeatDto> createSeat(@RequestBody TrainSeatDto trainSeatDto){
        return new ResponseEntity<>(trainSeatService.createSeatInfo(trainSeatDto), HttpStatus.CREATED);
    }

    //get dibba of trainSchedule
    @GetMapping("/train/{scheduleId}")
    public ResponseEntity<List<TrainSeatDto>>  getSeatsByScheduleId(@PathVariable Long scheduleId){
        return new ResponseEntity<>(trainSeatService.getSeatInfoByTrainScheduleId(scheduleId),HttpStatus.OK);
    }

    @DeleteMapping("/{seatId}")
    public ResponseEntity<Void> deleteSeat(@PathVariable Long seatId){
        trainSeatService.deleteSeatInfo(seatId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{seatId}")
    public ResponseEntity<TrainSeatDto> updateSeatInfo(@PathVariable Long seatId,@RequestBody TrainSeatDto trainSeatDto){
        return new ResponseEntity<>(trainSeatService.updateSeatInfo(seatId,trainSeatDto),HttpStatus.OK);
    }


}
