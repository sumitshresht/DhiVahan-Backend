package com.autoservice.dhivahan.service;

import com.autoservice.dhivahan.entity.TelematicsData;
import com.autoservice.dhivahan.repository.TelematicsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class TelematicsSimulatorService {

    @Autowired
    private TelematicsRepository telematicsRepo;

    private final Random random = new Random();

    // Runs every 10 seconds
    @Scheduled(fixedRate = 60000)
    public void generateTelematicsData() {

        TelematicsData data = new TelematicsData();

        // IMPORTANT: Use an existing chassis number
        data.setChassisNumber("CHS1001");

        // Generate realistic values
        data.setEngineTemperature(80 + random.nextDouble() * 40);   // 80–120 °C
        data.setBatteryVoltage(11 + random.nextDouble() * 2);       // 11–13 V
        data.setEngineRpm(1500 + random.nextInt(4000));             // 1500–5500
        data.setSpeed(random.nextInt(120));                          // 0–120 km/h
        data.setOdometer(45000 + random.nextInt(100));              // Slowly increasing
        data.setFuelLevel(10 + random.nextDouble() * 70);           // 10–80 %

        // Occasionally send a DTC code
        if (random.nextDouble() > 0.8) {
            data.setDtcCode("P0301"); // Engine misfire
        } else {
            data.setDtcCode(null);
        }

        data.setTimestamp(LocalDateTime.now());

        telematicsRepo.save(data);

        System.out.println("[TELEMATICS SIMULATOR] Data pushed for " + data.getChassisNumber());
    }
}
