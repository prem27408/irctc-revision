package com.substring.irctc.irctc_backend_revision.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StationDto {

    private Long id;
    @NotBlank(message ="station code is required" )
    @Size(min=3,max=10,message = "size must be from 3 to 10 character")
    private String code;
    @NotBlank(message = "station name cannot be blank")
    private String name;
    @NotBlank(message = "station city cannot be blank")
    private String city;
    @NotBlank(message = "station state cannot be blank")
    private String state;
}
