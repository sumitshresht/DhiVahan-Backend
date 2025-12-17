package com.autoservice.dhivahan.repository;

import com.autoservice.dhivahan.entity.ServiceCenter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ServiceCenterRepository extends JpaRepository<ServiceCenter, Long> {

    Optional<ServiceCenter> findByUsername(String username);
}
