package com.autoservice.dhivahan.controller;

import com.autoservice.dhivahan.entity.ServiceCenter;
import com.autoservice.dhivahan.repository.ServiceCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/service-center/auth")
public class ServiceCenterAuthController {

    @Autowired
    private ServiceCenterRepository serviceCenterRepo;

    @PostMapping("/login")
    public ServiceCenter login(@RequestBody ServiceCenter loginRequest) {

        Optional<ServiceCenter> centerOpt =
                serviceCenterRepo.findByUsername(loginRequest.getUsername());

        if (centerOpt.isEmpty()) {
            throw new RuntimeException("Invalid username");
        }

        ServiceCenter center = centerOpt.get();

        if (!center.getPassword().equals(loginRequest.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return center;
    }
}
