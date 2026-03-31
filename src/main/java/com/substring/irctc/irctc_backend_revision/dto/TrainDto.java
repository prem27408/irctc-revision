package com.substring.irctc.irctc_backend_revision.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrainDto {

    private Long id;

    @NotEmpty(message = "train number is required !!")
    @Size(min=3,max=10,message = "Invalid length of train number")
    @Pattern(regexp = "^[0-9]+$",message="Invalid train number , contains only number")
    private String number;

    @Pattern(regexp = "^[A-Za-z ]+$",message = "Inavlid train name,Alphabets and hyphons only allowed")
    private String name;

//    @ValidCoach
//    private int coaches;

    private Integer totalDistance;

    private StationDto sourceStation;
//    private Long sourceStationId;

    private StationDto destinationStation;
//    private Long destinationStationId;

//    @Email(message = "Invalid email")
//    private String email;


}
