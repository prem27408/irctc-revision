package com.substring.irctc.irctc_backend_revision.repositories;

import com.substring.irctc.irctc_backend_revision.entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StationRespository extends JpaRepository<Station,Long> {
}
