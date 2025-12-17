package com.autoservice.dhivahan.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "service_centers")
public class ServiceCenter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;
    private String city;

    private double latitude;
    private double longitude;

    // 🔐 LOGIN CREDENTIALS (PROTOTYPE)
    @Column(unique = true)
    private String username;

    private String password;
}
