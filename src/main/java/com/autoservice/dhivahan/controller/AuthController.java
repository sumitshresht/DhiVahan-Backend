package com.autoservice.dhivahan.controller;

import com.autoservice.dhivahan.entity.Vehicle;
import com.autoservice.dhivahan.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private VehicleRepository vehicleRepo;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        Vehicle vehicle = vehicleRepo.findById(request.getChassisNumber())
                .orElseThrow(() -> new RuntimeException("Invalid chassis number"));

        if (!vehicle.getOwner().getDob().equals(request.getDob())) {
            return new LoginResponse(
                    "FAILED",
                    "Invalid DOB",
                    null,
                    null
            );
        }

        return new LoginResponse(
                "SUCCESS",
                "Login successful",
                vehicle.getOwner().getOwnerId(),
                vehicle.getChassisNumber()
        );
    }
}
