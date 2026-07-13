package com.sjgi.veeis.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class VehicleDetectionRequest {

    @NotBlank
    private String cameraCode;

    @NotBlank
    private String vehicleNumber;

    private LocalDateTime capturedAt;
}