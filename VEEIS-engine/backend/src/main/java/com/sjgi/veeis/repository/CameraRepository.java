package com.sjgi.veeis.repository;

import com.sjgi.veeis.entity.Camera;
import com.sjgi.veeis.entity.CameraStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CameraRepository extends JpaRepository<Camera, Long> {

    Optional<Camera> findByCameraCode(String cameraCode);

    long countByStatus(CameraStatus status);
}