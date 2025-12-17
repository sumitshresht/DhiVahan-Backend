package com.autoservice.dhivahan.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "telematics_data")
public class TelematicsData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String chassisNumber;

    private double engineTemperature;
    private double batteryVoltage;
    private int engineRpm;
    private int speed;
    private int odometer;
    private double fuelLevel;

    private String dtcCode;

    private LocalDateTime timestamp;

    // getters & setters
}
