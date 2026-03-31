package com.substring.irctc.irctc_backend_revision.repositories;

import com.substring.irctc.irctc_backend_revision.entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainRepository extends JpaRepository<Train,Long> {


}
