package com.sjgi.veeis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovementHistoryResponse {

    private Long serialNumber;

    private String vehicleNumber;

    private String entryTime;

    private String exitTime;

    private String movementStatus;

    private Long monthlyVisits;

}