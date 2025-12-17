package com.autoservice.dhivahan.controller;

import com.autoservice.dhivahan.entity.ServiceBooking;
import com.autoservice.dhivahan.repository.ServiceBookingRepository;
import com.autoservice.dhivahan.service.ServiceBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class ServiceBookingController {

    @Autowired
    private ServiceBookingService bookingService;

    // USER CLICKS "BOOK SERVICE"
    @PostMapping("/book")
    public ServiceBooking bookService(@RequestBody Map<String, String> request) {

        Long ownerId = Long.valueOf(request.get("ownerId"));
        String chassisNumber = request.get("chassisNumber");
        Long serviceCenterId = Long.valueOf(request.get("serviceCenterId"));

        // Appointment time sent by frontend OR auto decided
        LocalDateTime appointmentTime =
                LocalDateTime.parse(request.get("appointmentTime"));

        return bookingService.bookService(
                ownerId,
                chassisNumber,
                serviceCenterId,
                appointmentTime
        );
    }

    @Autowired
    private ServiceBookingRepository bookingRepo;

    // SERVICE CENTER DASHBOARD
    @GetMapping("/service-center/{serviceCenterId}")
    public List<ServiceBooking> getBookingsForServiceCenter(
            @PathVariable Long serviceCenterId) {

        return bookingRepo.findByServiceCenterId(serviceCenterId);
    }

    @PutMapping("/{bookingId}/status")
    public ServiceBooking updateStatus(
            @PathVariable Long bookingId,
            @RequestParam String status) {

        ServiceBooking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(status);
        return bookingRepo.save(booking);
    }


}
