package com.autoservice.dhivahan.service;

import com.autoservice.dhivahan.entity.TelematicsData;
import com.autoservice.dhivahan.model.FailureResult;
import com.autoservice.dhivahan.model.FailureType;
import org.springframework.stereotype.Service;

@Service
public class FailureDetectionService {

    public FailureResult detectFailure(TelematicsData data) {

        if (data.getEngineTemperature() > 105 && data.getDtcCode() != null) {
            return new FailureResult(
                    FailureType.ENGINE_OVERHEATING,
                    "CRITICAL",
                    "Engine overheating detected"
            );
        }

        if (data.getBatteryVoltage() < 11.8) {
            return new FailureResult(
                    FailureType.BATTERY_FAILURE,
                    "MEDIUM",
                    "Battery voltage is low"
            );
        }

        if (data.getOdometer() > 40000) {
            return new FailureResult(
                    FailureType.BRAKE_WEAR,
                    "MEDIUM",
                    "Brake wear likely due to high mileage"
            );
        }

        if (data.getFuelLevel() < 10 && data.getDtcCode() != null) {
            return new FailureResult(
                    FailureType.FUEL_SYSTEM_ISSUE,
                    "LOW",
                    "Fuel system issue suspected"
            );
        }

        if (data.getOdometer() % 10000 == 0) {
            return new FailureResult(
                    FailureType.SERVICE_DUE,
                    "LOW",
                    "Routine service due"
            );
        }

        return new FailureResult(
                FailureType.NO_ISSUE,
                "NONE",
                "Vehicle operating normally"
        );
    }
}
