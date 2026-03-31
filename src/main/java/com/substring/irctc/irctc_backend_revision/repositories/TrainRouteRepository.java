package com.substring.irctc.irctc_backend_revision.repositories;

import com.substring.irctc.irctc_backend_revision.entity.Train;
import com.substring.irctc.irctc_backend_revision.entity.TrainRoute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainRouteRepository extends JpaRepository<TrainRoute,Long> {

  //train Route main train present hai isliye findByTrain possible hai
//  List<TrainRoute> findByTrain(Train train);

  @Query("SELECT tr FROM TrainRoute tr WHERE tr.train.id=?1 order by tr.stationOrder")
  List<TrainRoute> findByTrainId(Long trainId);
}
