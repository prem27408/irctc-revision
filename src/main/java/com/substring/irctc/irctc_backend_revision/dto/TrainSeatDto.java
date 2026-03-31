package com.substring.irctc.irctc_backend_revision.dto;

import com.substring.irctc.irctc_backend_revision.entity.CoachType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrainSeatDto {

    private Long id;
    private Long trainScheduleId;
    private CoachType coachType;
    private Integer totalSeats;
    private String availableSeats;
    private BigDecimal price;
    private Integer seatNumberToAssign;
    private Integer trainSeatOrder;
}
