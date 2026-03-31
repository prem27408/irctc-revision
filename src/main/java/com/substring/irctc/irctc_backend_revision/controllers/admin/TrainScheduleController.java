package com.substring.irctc.irctc_backend_revision.controllers.admin;

import com.substring.irctc.irctc_backend_revision.dto.TrainScheduleDto;
import com.substring.irctc.irctc_backend_revision.service.TrainScheduleService;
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
@RequestMapping("/admin/train-schedules")
public class TrainScheduleController {

    private TrainScheduleService trainScheduleService;

    public TrainScheduleController(TrainScheduleService trainScheduleService) {
        this.trainScheduleService = trainScheduleService;
    }

    @PostMapping
    public ResponseEntity<TrainScheduleDto> create(@RequestBody TrainScheduleDto trainScheduleDto){
        return new ResponseEntity<>(this.trainScheduleService.createSchedule(trainScheduleDto), HttpStatus.OK);
    }

    @GetMapping("/train/{trainId}")
    public ResponseEntity<List<TrainScheduleDto>> getScheduleByTrainId(@PathVariable Long trainId){
        return new ResponseEntity<>(trainScheduleService.getScheduleByTrainId(trainId),HttpStatus.OK);
    }

    @PutMapping("/{trainId}")
    public ResponseEntity<TrainScheduleDto> updateTrainSchedule(@PathVariable Long trainId,@RequestBody TrainScheduleDto trainScheduleDto){
        return new ResponseEntity<>(trainScheduleService.updateTrainSchedule(trainId,trainScheduleDto),HttpStatus.OK);
    }

    @DeleteMapping("/{trainScheduleId}")
    public ResponseEntity<TrainScheduleDto> deleteTrainSchedule(@PathVariable Long trainScheduleId){
        trainScheduleService.deleteTrainSchedule(trainScheduleId);
        return ResponseEntity.noContent().build();
    }


}
