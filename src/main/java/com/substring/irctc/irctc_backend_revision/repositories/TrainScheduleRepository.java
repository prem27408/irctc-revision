package com.substring.irctc.irctc_backend_revision.repositories;

import com.substring.irctc.irctc_backend_revision.entity.TrainSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainScheduleRepository extends JpaRepository<TrainSchedule,Long> {

    @Query("SELECT ts FROM TrainSchedule ts WHERE ts.train.id=?1")
    List<TrainSchedule> findByTrainId(Long trainId);
}
