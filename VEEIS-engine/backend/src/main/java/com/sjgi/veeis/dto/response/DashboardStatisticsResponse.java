package com.sjgi.veeis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DashboardStatisticsResponse {

    private long vehiclesInside;

    private long todayEntries;

    private long todayExits;

    private long activeCameras;

}