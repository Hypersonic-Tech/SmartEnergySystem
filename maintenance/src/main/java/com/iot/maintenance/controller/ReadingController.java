
package com.iot.maintenance.controller;
import com.iot.maintenance.dto.ReadingRequest;
import jakarta.validation.Valid;
import com.iot.maintenance.entity.SensorReading;
import com.iot.maintenance.service.ReadingService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {

    private final ReadingService readingService;

    public ReadingController(ReadingService readingService) {
        this.readingService = readingService;
    }

    @PostMapping
    public ResponseEntity<SensorReading> saveReading(
            @Valid @RequestBody ReadingRequest request) {

        SensorReading savedReading =
                readingService.saveReading(request);

        return new ResponseEntity<>(
                savedReading,
                HttpStatus.CREATED
        );
    }

    // Get all readings
    @GetMapping
    public ResponseEntity<List<SensorReading>> getAllReadings() {

        return ResponseEntity.ok(
                readingService.getAllReadings()
        );
    }

    // Get reading by ID
    @GetMapping("/{id}")
    public ResponseEntity<SensorReading> getReadingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                readingService.getReadingById(id)
        );
    }

    // Get total number of readings
    @GetMapping("/count")
    public ResponseEntity<Long> getTotalReadings() {

        return ResponseEntity.ok(
                readingService.getTotalReadings()
        );
    }


    @GetMapping("/latest")
    public ResponseEntity<SensorReading> getLatestReading() {

        return readingService.getLatestReading()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

}
