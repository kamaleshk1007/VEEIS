package com.sjgi.veeis.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "vehicle_movement")
@Getter
@Setter
public class VehicleMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movement_id")
    private Long movementId;

    @Column(name = "vehicle_number", nullable = false)
    private String vehicleNumber;

    @ManyToOne
    @JoinColumn(name = "entry_camera_id", nullable = false)
    private Camera entryCamera;

    @Column(name = "entry_time", nullable = false)
    private LocalDateTime entryTime;

    @ManyToOne
    @JoinColumn(name = "exit_camera_id")
    private Camera exitCamera;

    @Column(name = "exit_time")
    private LocalDateTime exitTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "movement_status", nullable = false)
    private MovementStatus movementStatus;
}