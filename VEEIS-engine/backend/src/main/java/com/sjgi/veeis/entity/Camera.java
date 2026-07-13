package com.sjgi.veeis.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "camera")
@Getter
@Setter
public class Camera {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "camera_id")
    private Long cameraId;

    @Column(name = "camera_code", nullable = false, unique = true)
    private String cameraCode;

    @Column(name = "camera_name", nullable = false)
    private String cameraName;

    @Column(nullable = false)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "camera_type", nullable = false)
    private CameraType cameraType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CameraStatus status;
}