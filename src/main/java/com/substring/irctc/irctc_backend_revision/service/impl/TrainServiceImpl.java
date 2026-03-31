package com.substring.irctc.irctc_backend_revision.service.impl;

import com.substring.irctc.irctc_backend_revision.dto.PagedResponse;
import com.substring.irctc.irctc_backend_revision.dto.TrainDto;
import com.substring.irctc.irctc_backend_revision.entity.Station;
import com.substring.irctc.irctc_backend_revision.entity.Train;
import com.substring.irctc.irctc_backend_revision.exceptions.ResourceNotFoundException;
import com.substring.irctc.irctc_backend_revision.repositories.StationRespository;
import com.substring.irctc.irctc_backend_revision.repositories.TrainRepository;
import com.substring.irctc.irctc_backend_revision.service.TrainService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class TrainServiceImpl implements TrainService {

    private TrainRepository trainRepository;
    private ModelMapper modelMapper;
    private StationRespository stationRespository;

    public TrainServiceImpl(TrainRepository trainRepository, ModelMapper modelMapper,StationRespository stationRespository){
      this.trainRepository=trainRepository;
      this.modelMapper=modelMapper;
      this.stationRespository=stationRespository;
    }

    public TrainDto add(TrainDto trainDto){
        Long sid = trainDto.getSourceStation().getId();
        Long did=trainDto.getDestinationStation().getId();

        Station sourceStation = stationRespository.findById(sid).orElseThrow(() -> new ResourceNotFoundException("source station not found:" + sid));
        Station destinationStation = stationRespository.findById(did).orElseThrow(() -> new ResourceNotFoundException("destination station not found:" + did));
        Train train = modelMapper.map(trainDto, Train.class);
        //agar direct dto kar denge toh pehle sirf id hi save hoga aur dubplication bhi ho sakta hai qki database hai already
        //id ho sakte hai, aur object dalenge toh object reference alag hote hai
        train.setSourceStation(sourceStation);
        train.setDestinationStation(destinationStation);
        Train savedTrain = trainRepository.save(train);
        return modelMapper.map(savedTrain, TrainDto.class);
    }



    public PagedResponse<TrainDto> all(int page, int size, String sortBy, String sortDir){
        //implementing Pagination
        //sorting
        Sort sort=sortDir.trim().equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable= PageRequest.of(page,size,sort);
        Page<Train> trainPage = trainRepository.findAll(pageable);
        Page<TrainDto> trainDtoPage = trainPage.map(train -> modelMapper.map(train, TrainDto.class));
        return PagedResponse.fromPage(trainDtoPage);


    }

    public TrainDto get(Long trainNo){
        Train train = trainRepository.findById(trainNo).orElseThrow(() -> new ResourceNotFoundException("Train not found"));
        return modelMapper.map(train,TrainDto.class);
    }

    @Override
    public TrainDto updateTrain(Long id, TrainDto trainDto) {
        Train existingTrain = trainRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Train not found"));
        existingTrain.setName(trainDto.getName());
        existingTrain.setNumber(trainDto.getNumber());
        existingTrain.setTotalDistance(trainDto.getTotalDistance());

        //fetch source and destination station
        Long sid = trainDto.getSourceStation().getId();
        Long did=trainDto.getDestinationStation().getId();

        Station sourceStation = stationRespository.findById(sid).orElseThrow(() -> new ResourceNotFoundException("source station not found:" + sid));
        Station destinationStation = stationRespository.findById(did).orElseThrow(() -> new ResourceNotFoundException("destination station not found:" + did));

        existingTrain.setSourceStation(sourceStation);
        existingTrain.setDestinationStation(destinationStation);

        Train savedTrain = trainRepository.save(existingTrain);
        return modelMapper.map(savedTrain, TrainDto.class);
    }

    public void delete(Long trainNo){
        Train train = trainRepository.findById(trainNo).orElseThrow(() -> new ResourceNotFoundException("Train not found"));
        trainRepository.delete(train);
    }


}
