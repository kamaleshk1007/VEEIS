package com.sjgi.veeis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LatestMovementResponse {

    private String vehicleNumber;

    private String cameraCode;

    private String cameraType;

    private String movementStatus;

    private String detectedAt;

}