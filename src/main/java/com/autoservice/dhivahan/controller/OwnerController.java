package com.autoservice.dhivahan.controller;

import com.autoservice.dhivahan.entity.Owner;
import com.autoservice.dhivahan.entity.Vehicle;
import com.autoservice.dhivahan.repository.OwnerRepository;
import com.autoservice.dhivahan.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/owners")
public class OwnerController {

    @Autowired
    private OwnerRepository ownerRepo;

    @Autowired
    private VehicleRepository vehicleRepo;

    @PostMapping
    public String createOwner(@RequestBody Owner owner) {

        // Save owner first
        Owner savedOwner = ownerRepo.save(owner);

        // Link vehicle with owner
        Vehicle vehicle = owner.getVehicle();
        vehicle.setOwner(savedOwner);

        vehicleRepo.save(vehicle);

        return "Owner and Vehicle created successfully";
    }

    @GetMapping("/{ownerId}")
    public Owner getOwnerById(@PathVariable Long ownerId) {
        return ownerRepo.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
    }

}
