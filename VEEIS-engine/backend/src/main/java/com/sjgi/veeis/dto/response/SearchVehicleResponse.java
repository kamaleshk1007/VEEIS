package com.sjgi.veeis.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SearchVehicleResponse {

    private String vehicleNumber;

    private long totalRecords;

    private long monthlyVisits;

    private String currentStatus;

    private String lastSeen;

    private List<MovementHistoryResponse> movements;

}