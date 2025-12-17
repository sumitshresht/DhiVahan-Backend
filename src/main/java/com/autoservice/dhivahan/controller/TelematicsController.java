package com.autoservice.dhivahan.controller;

import com.autoservice.dhivahan.entity.TelematicsData;
import com.autoservice.dhivahan.model.FailureResult;
import com.autoservice.dhivahan.repository.TelematicsRepository;
import com.autoservice.dhivahan.service.FailureDetectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/telematics")
public class TelematicsController {

    @Autowired
    private TelematicsRepository repo;

    @PostMapping("/push")
    public String pushTelematics(@RequestBody TelematicsData data) {
        data.setTimestamp(LocalDateTime.now());
        repo.save(data);
        return "Telematics data saved";
    }

    @Autowired
    private FailureDetectionService failureService;

    @GetMapping("/failure/{chassisNumber}")
    public FailureResult failureResult(@PathVariable String chassisNumber) {

        TelematicsData data = repo
                .findTopByChassisNumberOrderByTimestampDesc(chassisNumber)
                .orElseThrow(() ->
                        new RuntimeException("No telematics data found"));

        // Detect failure on latest data
        return failureService.detectFailure(data);
    }
}
