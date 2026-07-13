package com.sjgi.veeis.service;

import com.sjgi.veeis.dto.response.DashboardStatisticsResponse;
import com.sjgi.veeis.dto.response.LatestMovementResponse;
import com.sjgi.veeis.dto.response.MovementHistoryResponse;
import com.sjgi.veeis.entity.CameraStatus;
import com.sjgi.veeis.entity.MovementStatus;
import com.sjgi.veeis.entity.VehicleMovement;
import com.sjgi.veeis.repository.CameraRepository;
import com.sjgi.veeis.repository.VehicleMovementRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class DashboardService {

    private final VehicleMovementRepository vehicleMovementRepository;
    private final CameraRepository cameraRepository;

    public DashboardService(
            VehicleMovementRepository vehicleMovementRepository,
            CameraRepository cameraRepository) {

        this.vehicleMovementRepository = vehicleMovementRepository;
        this.cameraRepository = cameraRepository;
    }

    public DashboardStatisticsResponse getStatistics() {

        DashboardStatisticsResponse response =
                new DashboardStatisticsResponse();

        LocalDate today = LocalDate.now();

        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.plusDays(1).atStartOfDay();

        response.setVehiclesInside(
                vehicleMovementRepository.countByMovementStatus(
                        MovementStatus.INSIDE
                )
        );

        response.setTodayEntries(
                vehicleMovementRepository.countByEntryTimeBetween(
                        start,
                        end
                )
        );

        response.setTodayExits(
                vehicleMovementRepository.countByExitTimeBetween(
                        start,
                        end
                )
        );

        response.setActiveCameras(
                cameraRepository.countByStatus(
                        CameraStatus.ACTIVE
                )
        );

        return response;
    }

    public LatestMovementResponse getLatestMovement() {

        LatestMovementResponse response =
                new LatestMovementResponse();

        Optional<VehicleMovement> movement =
                vehicleMovementRepository.findFirstByOrderByEntryTimeDesc();

        if (movement.isEmpty()) {
            return response;
        }

        VehicleMovement latest = movement.get();

        response.setVehicleNumber(latest.getVehicleNumber());
        response.setMovementStatus(latest.getMovementStatus().name());

        if (latest.getMovementStatus() == MovementStatus.INSIDE) {

            response.setCameraCode(
                    latest.getEntryCamera().getCameraCode()
            );

            response.setCameraType(
                    latest.getEntryCamera().getCameraType().name()
            );

            response.setDetectedAt(
                    latest.getEntryTime().toString()
            );

        } else {

            response.setCameraCode(
                    latest.getExitCamera().getCameraCode()
            );

            response.setCameraType(
                    latest.getExitCamera().getCameraType().name()
            );

            response.setDetectedAt(
                    latest.getExitTime().toString()
            );

        }

        return response;
    }
    public List<MovementHistoryResponse> getRecentMovements() {

    List<VehicleMovement> movements =
            vehicleMovementRepository.findTop20ByOrderByEntryTimeDesc();

    List<MovementHistoryResponse> response =
            new ArrayList<>();

    for (VehicleMovement movement : movements) {

        MovementHistoryResponse dto =
                new MovementHistoryResponse();

        dto.setVehicleNumber(
                movement.getVehicleNumber()
        );

        dto.setEntryCamera(
                movement.getEntryCamera().getCameraCode()
        );

        dto.setEntryTime(
                movement.getEntryTime().toString()
        );

        if (movement.getExitCamera() != null) {

            dto.setExitCamera(
                    movement.getExitCamera().getCameraCode()
            );

        }

        if (movement.getExitTime() != null) {

            dto.setExitTime(
                    movement.getExitTime().toString()
            );

        }

        dto.setMovementStatus(
                movement.getMovementStatus().name()
        );

        response.add(dto);
    }

    return response;
}
public List<MovementHistoryResponse> searchVehicle(String vehicleNumber) {

    List<VehicleMovement> movements =
            vehicleMovementRepository
                    .findByVehicleNumberOrderByEntryTimeDesc(vehicleNumber);

    List<MovementHistoryResponse> response =
            new ArrayList<>();

    for (VehicleMovement movement : movements) {

        MovementHistoryResponse dto =
                new MovementHistoryResponse();

        dto.setVehicleNumber(movement.getVehicleNumber());

        dto.setEntryCamera(
                movement.getEntryCamera().getCameraCode()
        );

        dto.setEntryTime(
                movement.getEntryTime().toString()
        );

        if (movement.getExitCamera() != null) {
            dto.setExitCamera(
                    movement.getExitCamera().getCameraCode()
            );
        }

        if (movement.getExitTime() != null) {
            dto.setExitTime(
                    movement.getExitTime().toString()
            );
        }

        dto.setMovementStatus(
                movement.getMovementStatus().name()
        );

        response.add(dto);
    }

    return response;
}
}