package com.substring.irctc.irctc_backend_revision.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrainScheduleDto {

    private Long id;

    private Long trainId;

    private LocalDateTime runDate;

    private Integer availableSeats;

}
