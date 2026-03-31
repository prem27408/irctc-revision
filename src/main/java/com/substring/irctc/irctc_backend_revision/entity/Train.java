package com.substring.irctc.irctc_backend_revision.entity;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name="trains")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Train {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    @ManyToOne
    @JoinColumn(name="source_station_id")
    private Station sourceStation;

    @ManyToOne
    @JoinColumn(name="destination_station_id")
    private Station destinationStation;

    //train routes
    //train schedule

    @OneToOne(cascade = CascadeType.ALL,orphanRemoval = true)
    private TrainImage trainImage;

    @OneToMany(mappedBy = "train")
    private List<TrainRoute> routes;

    @OneToMany(mappedBy = "train")
    private List<TrainSchedule> schedules;

//    @Email(message = "Invalid email")
//    private String email;


}
