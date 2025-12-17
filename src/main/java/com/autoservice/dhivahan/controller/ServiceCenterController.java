package com.autoservice.dhivahan.controller;

import com.autoservice.dhivahan.entity.ServiceCenter;
import com.autoservice.dhivahan.repository.ServiceCenterRepository;
import com.autoservice.dhivahan.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/service-centers")
public class ServiceCenterController {

    @Autowired
    private ServiceCenterRepository repo;

    // 1️⃣ Create service center (mock data)
    @PostMapping
    public ServiceCenter createServiceCenter(@RequestBody ServiceCenter center) {
        return repo.save(center);
    }

    // 2️⃣ Get all service centers
    @GetMapping
    public List<ServiceCenter> getAllCenters() {
        return repo.findAll();
    }


    @Autowired
    private LocationService locationService;

    @PostMapping("/best_match")
    public ServiceCenter findNearestCenter(
            @RequestBody Map<String, Double> location) {

        double latitude = location.get("latitude");
        double longitude = location.get("longitude");

        return repo.findAll().stream()
                .min((c1, c2) -> {
                    double d1 = locationService.calculateDistance(
                            latitude, longitude,
                            c1.getLatitude(), c1.getLongitude());

                    double d2 = locationService.calculateDistance(
                            latitude, longitude,
                            c2.getLatitude(), c2.getLongitude());

                    return Double.compare(d1, d2);
                })
                .orElseThrow(() -> new RuntimeException("No service centers found"));
    }


}
