package com.substring.irctc.irctc_backend_revision.controllers.admin;

import com.substring.irctc.irctc_backend_revision.config.AppConstants;
import com.substring.irctc.irctc_backend_revision.dto.PagedResponse;
import com.substring.irctc.irctc_backend_revision.dto.StationDto;
import com.substring.irctc.irctc_backend_revision.dto.TrainDto;
import com.substring.irctc.irctc_backend_revision.service.StationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/stations")
public class StationController {

    //create stations
    private StationService stationService;

    public StationController(StationService stationService) {
        this.stationService = stationService;
    }

    @PostMapping
    public ResponseEntity<StationDto> createStations(@Valid @RequestBody StationDto stationDto){
        return new ResponseEntity<StationDto>(stationService.createStation(stationDto), HttpStatus.CREATED);
    }

    @GetMapping
    public PagedResponse<StationDto> getAllStations(
            @RequestParam(value = "page",defaultValue = "0") int page,
            @RequestParam(value = "size",defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
            @RequestParam(value = "sortBy",defaultValue = "name") String sortBy,
            @RequestParam(value = "sortDir",defaultValue = "asc") String sortDir
    ){
        PagedResponse<StationDto> stationDtos = stationService.getAllStations(page, size, sortBy, sortDir);
        return stationDtos;
    }

    @GetMapping("/{id}")
    public ResponseEntity<StationDto> getStationById(@PathVariable Long id){
        return new ResponseEntity<>(stationService.getById(id),HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StationDto> updateStation(@PathVariable Long id, @RequestBody StationDto stationDto){
        return new ResponseEntity<>(stationService.update(id,stationDto),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStation(@PathVariable Long id){

        stationService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
