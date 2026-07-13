package com.sjgi.veeis.service;

import com.sjgi.veeis.dto.request.VehicleDetectionRequest;
import com.sjgi.veeis.dto.response.VehicleDetectionResponse;
import com.sjgi.veeis.entity.*;
import com.sjgi.veeis.exception.CameraInactiveException;
import com.sjgi.veeis.exception.CameraNotFoundException;
import com.sjgi.veeis.exception.VehicleAlreadyInsideException;
import com.sjgi.veeis.exception.VehicleNotInsideException;
import com.sjgi.veeis.repository.CameraRepository;
import com.sjgi.veeis.repository.VehicleMovementRepository;
import org.springframework.stereotype.Service;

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

        Optional<VehicleMovement> activeMovement =
                vehicleMovementRepository.findByVehicleNumberAndMovementStatus(
                        request.getVehicleNumber(),
                        MovementStatus.INSIDE
                );

        // ENTRY CAMERA
        if (camera.getCameraType() == CameraType.ENTRY) {

            if (activeMovement.isPresent()) {
                throw new VehicleAlreadyInsideException(
                        "Vehicle is already inside."
                );
            }

            VehicleMovement movement = createEntryMovement(camera, request);

            vehicleMovementRepository.save(movement);

            return createSuccessResponse(
                    "Vehicle entered successfully.",
                    request.getVehicleNumber(),
                    camera.getCameraType().name(),
                    MovementStatus.INSIDE.name(),
                    request.getCapturedAt().toString()
            );
        }

        // EXIT CAMERA
        return processExit(camera, request);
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
        movement.setEntryTime(request.getCapturedAt());
        movement.setMovementStatus(MovementStatus.INSIDE);

        return movement;
    }

    private VehicleDetectionResponse processExit(
            Camera camera,
            VehicleDetectionRequest request) {

        Optional<VehicleMovement> activeMovement =
                vehicleMovementRepository.findByVehicleNumberAndMovementStatus(
                        request.getVehicleNumber(),
                        MovementStatus.INSIDE
                );

        if (activeMovement.isEmpty()) {
            throw new VehicleNotInsideException(
                    "Vehicle is not inside the campus."
            );
        }

        VehicleMovement movement = activeMovement.get();

        movement.setExitCamera(camera);
        movement.setExitTime(request.getCapturedAt());
        movement.setMovementStatus(MovementStatus.OUTSIDE);

        vehicleMovementRepository.save(movement);

        return createSuccessResponse(
                "Vehicle exited successfully.",
                request.getVehicleNumber(),
                camera.getCameraType().name(),
                MovementStatus.OUTSIDE.name(),
                request.getCapturedAt().toString()
        );
    }

    private VehicleDetectionResponse createSuccessResponse(
            String message,
            String vehicleNumber,
            String cameraType,
            String movementStatus,
            String detectedAt) {

        VehicleDetectionResponse response = new VehicleDetectionResponse();

        response.setSuccess(true);
        response.setMessage(message);
        response.setVehicleNumber(vehicleNumber);
        response.setCameraType(cameraType);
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