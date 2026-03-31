package com.substring.irctc.irctc_backend_revision.dto;

import com.substring.irctc.irctc_backend_revision.entity.Station;
import com.substring.irctc.irctc_backend_revision.entity.Train;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TrainRouteDto {

    private Long id;
    private TrainDto train;
    private StationDto station;
    private Integer stationOrder;
    private LocalTime arrivalTime;
    private  LocalTime departureTime;
    private Integer haltMinutes;
    private Integer distanceFromSource;
}
