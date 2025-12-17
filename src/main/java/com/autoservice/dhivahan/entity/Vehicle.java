package com.autoservice.dhivahan.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    private String chassisNumber;

    private String vehicleModel;
    private int manufacturingYear;
    private String fuelType;

    @OneToOne
    @JoinColumn(name = "owner_id", referencedColumnName = "ownerId")
    @JsonBackReference
    private Owner owner;
}
