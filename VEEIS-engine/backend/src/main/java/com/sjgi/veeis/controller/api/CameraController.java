package com.sjgi.veeis.controller.api;

import com.sjgi.veeis.entity.Camera;
import com.sjgi.veeis.service.CameraService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CameraController {

    private final CameraService cameraService;

    public CameraController(CameraService cameraService) {
        this.cameraService = cameraService;
    }

    @GetMapping("/cameras")
    public List<Camera> getAllCameras() {
        return cameraService.getAllCameras();
    }
}