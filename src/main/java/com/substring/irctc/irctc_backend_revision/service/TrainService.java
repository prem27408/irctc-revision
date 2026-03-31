package com.substring.irctc.irctc_backend_revision.service;

import com.substring.irctc.irctc_backend_revision.dto.PagedResponse;
import com.substring.irctc.irctc_backend_revision.dto.TrainDto;

public interface TrainService {

    public TrainDto add(TrainDto trainDto);

    public PagedResponse<TrainDto> all(int page, int size, String sortBy, String sortDir);

    public TrainDto get(Long trainNo);

    public void delete(Long trainNo);

    public TrainDto updateTrain(Long id,TrainDto trainDto);
}
