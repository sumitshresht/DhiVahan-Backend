package com.autoservice.dhivahan.service;

import com.autoservice.dhivahan.entity.ServiceBooking;
import com.autoservice.dhivahan.repository.ServiceBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ServiceBookingService {

    @Autowired
    private ServiceBookingRepository bookingRepo;

    public ServiceBooking bookService(
            Long ownerId,
            String chassisNumber,
            Long serviceCenterId,
            LocalDateTime appointmentTime
    ) {

        ServiceBooking booking = new ServiceBooking();

        booking.setOwnerId(ownerId);
        booking.setChassisNumber(chassisNumber);
        booking.setServiceCenterId(serviceCenterId);

        booking.setBookingTime(LocalDateTime.now());
        booking.setAppointmentTime(appointmentTime);

        // Mock token number
        booking.setTokenNumber("TOKEN-" + UUID.randomUUID().toString().substring(0, 6));

        booking.setStatus("BOOKED");

        return bookingRepo.save(booking);
    }
}
