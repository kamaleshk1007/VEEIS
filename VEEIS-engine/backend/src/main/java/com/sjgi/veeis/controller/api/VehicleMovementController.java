package com.sjgi.veeis.controller.api;

import com.sjgi.veeis.dto.request.VehicleDetectionRequest;
import com.sjgi.veeis.dto.response.VehicleDetectionResponse;
import com.sjgi.veeis.service.VehicleMovementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/vehicle")
public class VehicleMovementController {

    private final VehicleMovementService vehicleMovementService;

    public VehicleMovementController(VehicleMovementService vehicleMovementService) {
        this.vehicleMovementService = vehicleMovementService;
    }

    @PostMapping("/detect")
    public VehicleDetectionResponse detectVehicle(
            @RequestBody VehicleDetectionRequest request) {

        return vehicleMovementService.processDetection(request);
    }
}