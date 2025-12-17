package com.autoservice.dhivahan.repository;

import com.autoservice.dhivahan.entity.ServiceBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceBookingRepository extends JpaRepository<ServiceBooking, Long> {

    List<ServiceBooking> findByOwnerId(Long ownerId);

    List<ServiceBooking> findByChassisNumber(String chassisNumber);

    List<ServiceBooking> findByServiceCenterId(Long serviceCenterId);
}
