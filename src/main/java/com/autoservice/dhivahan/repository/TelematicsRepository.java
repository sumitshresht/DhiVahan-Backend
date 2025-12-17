package com.autoservice.dhivahan.repository;

import com.autoservice.dhivahan.entity.TelematicsData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface TelematicsRepository extends JpaRepository<TelematicsData, Long> {

    Optional<TelematicsData>
    findTopByChassisNumberOrderByTimestampDesc(String chassisNumber);
}
