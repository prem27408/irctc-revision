package com.substring.irctc.irctc_backend_revision.repositories;

import com.substring.irctc.irctc_backend_revision.entity.TrainImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainImageRepository extends JpaRepository<TrainImage,Long> {
}
