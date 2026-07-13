package com.sjgi.veeis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovementHistoryResponse {

    private String vehicleNumber;

    private String entryCamera;

    private String entryTime;

    private String exitCamera;

    private String exitTime;

    private String movementStatus;

}