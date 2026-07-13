package com.sjgi.veeis.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CameraNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleCameraNotFound(CameraNotFoundException ex) {

        return Map.of(
                "success", false,
                "message", ex.getMessage(),
                "timestamp", LocalDateTime.now()
        );
    }

    @ExceptionHandler(CameraInactiveException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleCameraInactive(CameraInactiveException ex) {

        return Map.of(
                "success", false,
                "message", ex.getMessage(),
                "timestamp", LocalDateTime.now()
        );
    }

    @ExceptionHandler(VehicleAlreadyInsideException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleVehicleAlreadyInside(VehicleAlreadyInsideException ex) {

        return Map.of(
                "success", false,
                "message", ex.getMessage(),
                "timestamp", LocalDateTime.now()
        );
    }

    @ExceptionHandler(VehicleNotInsideException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleVehicleNotInside(VehicleNotInsideException ex) {

        return Map.of(
                "success", false,
                "message", ex.getMessage(),
                "timestamp", LocalDateTime.now()
        );
    }
}