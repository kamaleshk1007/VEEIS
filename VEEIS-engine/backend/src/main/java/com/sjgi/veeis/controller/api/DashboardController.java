package com.sjgi.veeis.controller.api;
import java.util.List;
import com.sjgi.veeis.dto.response.MovementHistoryResponse;
import com.sjgi.veeis.dto.response.DashboardStatisticsResponse;
import com.sjgi.veeis.dto.response.LatestMovementResponse;
import com.sjgi.veeis.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.sjgi.veeis.dto.response.LatestMovementResponse;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import com.sjgi.veeis.dto.response.MovementHistoryResponse;
@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/statistics")
    public DashboardStatisticsResponse statistics() {
        return dashboardService.getStatistics();
    }
    @GetMapping("/latest")
public LatestMovementResponse latest() {

    return dashboardService.getLatestMovement();

}
@GetMapping("/history")
public List<MovementHistoryResponse> history() {

    return dashboardService.getRecentMovements();

}
@GetMapping("/search")
public List<MovementHistoryResponse> search(
        @RequestParam String vehicle) {

    return dashboardService.searchVehicle(vehicle);

}
}