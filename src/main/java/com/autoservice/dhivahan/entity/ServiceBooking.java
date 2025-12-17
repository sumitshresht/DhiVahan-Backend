package com.autoservice.dhivahan.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "service_bookings")
public class ServiceBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    // Who booked
    private Long ownerId;
    private String chassisNumber;

    // Where
    private Long serviceCenterId;

    // Booking details
    private String tokenNumber;
    private LocalDateTime bookingTime;
    private LocalDateTime appointmentTime;

    private String status; // BOOKED, COMPLETED, CANCELLED
}
