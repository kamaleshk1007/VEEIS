package com.sjgi.veeis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleDetectionResponse {

    private boolean success;

    private String message;

    private String vehicleNumber;

    private String cameraType;

    private String movementStatus;

    private String detectedAt;
}