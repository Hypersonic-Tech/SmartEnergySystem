
package com.iot.maintenance.service;
import com.iot.maintenance.dto.ReadingRequest;

import com.iot.maintenance.entity.SensorReading;
import com.iot.maintenance.exception.ResourceNotFoundException;
import com.iot.maintenance.repository.ReadingRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReadingService {

    private final ReadingRepository readingRepository;


    // Save a new sensor reading
    public SensorReading saveReading(ReadingRequest request) {

        SensorReading reading = new SensorReading();

        reading.setDeviceId(request.getDeviceId());
        reading.setVoltage(request.getVoltage());
        reading.setCurrent(request.getCurrent());
        reading.setPower(request.getPower());
        reading.setEnergy(request.getEnergy());

        return readingRepository.save(reading);
    }

    public ReadingService(ReadingRepository readingRepository) {
        this.readingRepository = readingRepository;
    }


    // Get all sensor readings
    public List<SensorReading> getAllReadings() {

        return readingRepository.findAll();
    }

    // Get reading by ID
    public SensorReading getReadingById(Long id) {
        return readingRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Reading not found with ID: " + id
                        )
                );
    }

    public Optional<SensorReading> getLatestReading() {
        return readingRepository.findTopByOrderByTimestampDesc();
    }

    // Get total number of readings
    public long getTotalReadings() {

        return readingRepository.count();
    }
}
