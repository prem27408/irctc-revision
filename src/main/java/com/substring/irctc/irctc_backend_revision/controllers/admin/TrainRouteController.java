package com.substring.irctc.irctc_backend_revision.controllers.admin;

import com.substring.irctc.irctc_backend_revision.dto.TrainRouteDto;
import com.substring.irctc.irctc_backend_revision.service.TrainRouteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/train-routes")
public class TrainRouteController {

    private TrainRouteService trainRouteService;

    public TrainRouteController(TrainRouteService trainRouteService) {
        this.trainRouteService = trainRouteService;
    }

    @PostMapping
    public ResponseEntity<TrainRouteDto> create(@RequestBody TrainRouteDto trainRouteDto){
        return new ResponseEntity<>(trainRouteService.addRoute(trainRouteDto), HttpStatus.CREATED);
    }

    @GetMapping("/train/{trainId}")
    public ResponseEntity<List<TrainRouteDto>> getRouteByTrainId(@PathVariable Long trainId){
        return new ResponseEntity<>(trainRouteService.getRouteByTrain(trainId),HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainRouteDto> updateTrainRoute(@PathVariable Long id,@RequestBody TrainRouteDto trainRouteDto){
        return new ResponseEntity<>(trainRouteService.updateRoute(id,trainRouteDto),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deleteTrainRoute(@PathVariable Long id){

        trainRouteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
