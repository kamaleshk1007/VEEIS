package com.sjgi.veeis.repository;

import com.sjgi.veeis.entity.MovementStatus;
import com.sjgi.veeis.entity.VehicleMovement;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface VehicleMovementRepository
        extends JpaRepository<VehicleMovement, Long> {

    Optional<VehicleMovement> findTopByVehicleNumberAndMovementStatusOrderByEntryTimeDesc(
            String vehicleNumber,
            MovementStatus movementStatus
    );

    Optional<VehicleMovement> findTopByVehicleNumberOrderByEntryTimeDesc(
            String vehicleNumber
    );

    long countByMovementStatus(MovementStatus movementStatus);

    long countByEntryTimeBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    long countByExitTimeBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    Optional<VehicleMovement> findFirstByOrderByEntryTimeDesc();

    List<VehicleMovement> findTop20ByOrderByEntryTimeDesc();

    List<VehicleMovement> findByVehicleNumberOrderByEntryTimeDesc(
            String vehicleNumber
    );

    // Count all movements of a vehicle
    long countByVehicleNumber(String vehicleNumber);

    // ==========================
    // REPORT MODULE
    // ==========================

    Page<VehicleMovement> findByEntryTimeBetweenOrderByEntryTimeDesc(
            LocalDateTime from,
            LocalDateTime to,
            Pageable pageable
    );

    long countByVehicleNumberAndEntryTimeBetween(
            String vehicleNumber,
            LocalDateTime from,
            LocalDateTime to
    );

}