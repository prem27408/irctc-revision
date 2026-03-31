package com.substring.irctc.irctc_backend_revision.repositories;

import com.substring.irctc.irctc_backend_revision.entity.TrainSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainSeatRepository extends JpaRepository<TrainSeat,Long> {

    @Query("SELECT ts FROM TrainSeat ts WHERE ts.trainSchedule.id = ?1 order by ts.trainSeatOrder")
    List<TrainSeat> findByTrainScheduleId(Long trainScheduleId);

}
