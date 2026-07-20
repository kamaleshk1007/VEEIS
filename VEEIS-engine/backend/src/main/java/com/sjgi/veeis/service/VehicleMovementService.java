package com.sjgi.veeis.service;

import com.sjgi.veeis.dto.request.VehicleDetectionRequest;
import com.sjgi.veeis.dto.response.VehicleDetectionResponse;
import com.sjgi.veeis.entity.*;
import com.sjgi.veeis.exception.CameraInactiveException;
import com.sjgi.veeis.exception.CameraNotFoundException;

import com.sjgi.veeis.repository.CameraRepository;
import com.sjgi.veeis.repository.VehicleMovementRepository;
import org.springframework.stereotype.Service;
import com.sjgi.veeis.constants.SystemConstants;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class VehicleMovementService {

    private final CameraRepository cameraRepository;
    private final VehicleMovementRepository vehicleMovementRepository;

    public VehicleMovementService(
            CameraRepository cameraRepository,
            VehicleMovementRepository vehicleMovementRepository) {

        this.cameraRepository = cameraRepository;
        this.vehicleMovementRepository = vehicleMovementRepository;
    }

   public VehicleDetectionResponse processDetection(VehicleDetectionRequest request) {

    Camera camera = validateCamera(request);
    Optional<VehicleMovement> lastMovement =
            vehicleMovementRepository.findTopByVehicleNumberOrderByEntryTimeDesc(
                    request.getVehicleNumber()
            );

    if (lastMovement.isPresent()) {

        VehicleMovement movement = lastMovement.get();

        LocalDateTime lastMovementTime =
                movement.getExitTime() != null
                        ? movement.getExitTime()
                        : movement.getEntryTime();

        Duration duration =
                Duration.between(lastMovementTime, LocalDateTime.now());

        if (duration.getSeconds() < SystemConstants.MOVEMENT_COOLDOWN_SECONDS) {

            return createErrorResponse(
                    "Vehicle movement ignored. Cooldown period is active.",
                    request.getVehicleNumber(),
                    LocalDateTime.now().toString()
            );
        }
    }
    Optional<VehicleMovement> activeMovement =
       vehicleMovementRepository.findTopByVehicleNumberAndMovementStatusOrderByEntryTimeDesc(
        request.getVehicleNumber(),
        MovementStatus.INSIDE
);
    // Vehicle is outside -> ENTRY
    if (activeMovement.isEmpty()) {

        VehicleMovement movement = createEntryMovement(camera, request);

        vehicleMovementRepository.save(movement);

        return createSuccessResponse(
                "Vehicle entered successfully.",
                request.getVehicleNumber(),
                "ENTRY",
                MovementStatus.INSIDE.name(),
                movement.getEntryTime().toString()
        );
    }

    // Vehicle is inside -> EXIT
    VehicleMovement movement = activeMovement.get();
    movement.setExitCamera(camera);
    movement.setExitTime(LocalDateTime.now());
    movement.setMovementStatus(MovementStatus.OUTSIDE);

    vehicleMovementRepository.save(movement);

    return createSuccessResponse(
            "Vehicle exited successfully.",
            request.getVehicleNumber(),
            "EXIT",
            MovementStatus.OUTSIDE.name(),
            movement.getExitTime().toString()
    );
}
    private Camera validateCamera(VehicleDetectionRequest request) {

        Optional<Camera> camera =
                cameraRepository.findByCameraCode(request.getCameraCode());

        if (camera.isEmpty()) {
            throw new CameraNotFoundException("Camera not found.");
        }

        if (camera.get().getStatus() == CameraStatus.INACTIVE) {
            throw new CameraInactiveException("Camera is inactive.");
        }

        return camera.get();
    }

   private VehicleMovement createEntryMovement(
            Camera camera,
            VehicleDetectionRequest request) {

        VehicleMovement movement = new VehicleMovement();

        movement.setVehicleNumber(request.getVehicleNumber());
        movement.setEntryCamera(camera);
        movement.setEntryTime(LocalDateTime.now());
        movement.setMovementStatus(MovementStatus.INSIDE);

        return movement;
    }

    private VehicleDetectionResponse createSuccessResponse(
            String message,
            String vehicleNumber,
            String eventType,
            String movementStatus,
            String detectedAt) {

        VehicleDetectionResponse response = new VehicleDetectionResponse();

        response.setSuccess(true);
        response.setMessage(message);
        response.setVehicleNumber(vehicleNumber);
        response.setEventType(eventType);
        response.setMovementStatus(movementStatus);
        response.setDetectedAt(detectedAt);

        return response;
    }

    private VehicleDetectionResponse createErrorResponse(
            String message,
            String vehicleNumber,
            String detectedAt) {

        VehicleDetectionResponse response = new VehicleDetectionResponse();

        response.setSuccess(false);
        response.setMessage(message);
        response.setVehicleNumber(vehicleNumber);
        response.setDetectedAt(detectedAt);

        return response;
    }
}