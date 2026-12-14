
package com.iot.maintenance.repository;

import com.iot.maintenance.entity.SensorReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReadingRepository
        extends JpaRepository<SensorReading, Long> {
    Optional<SensorReading> findTopByOrderByTimestampDesc();

}
