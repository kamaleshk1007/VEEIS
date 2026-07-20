package com.sjgi.veeis.service;

import com.sjgi.veeis.dto.response.ReportRowResponse;
import com.sjgi.veeis.entity.VehicleMovement;
import com.sjgi.veeis.repository.VehicleMovementRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReportService {

    private final VehicleMovementRepository vehicleMovementRepository;

    public ReportService(VehicleMovementRepository vehicleMovementRepository) {
        this.vehicleMovementRepository = vehicleMovementRepository;
    }

    public Page<ReportRowResponse> generateReport(
            LocalDate from,
            LocalDate to,
            int page,
            int size) {

        LocalDateTime fromDateTime = from.atStartOfDay();
        LocalDateTime toDateTime = to.plusDays(1).atStartOfDay();

        Pageable pageable =
                PageRequest.of(page, size);

        Page<VehicleMovement> movements =
                vehicleMovementRepository
                        .findByEntryTimeBetweenOrderByEntryTimeDesc(
                                fromDateTime,
                                toDateTime,
                                pageable
                        );

        List<ReportRowResponse> rows = new ArrayList<>();

        long serial =
                (long) page * size + 1;

        for (VehicleMovement movement : movements.getContent()) {

            ReportRowResponse dto =
                    new ReportRowResponse();

            dto.setSerialNumber(serial++);

            dto.setVehicleNumber(
                    movement.getVehicleNumber()
            );

            dto.setEntryTime(
                    movement.getEntryTime().toString()
            );

            dto.setExitTime(
                    movement.getExitTime() == null ?
                            "-" :
                            movement.getExitTime().toString()
            );

            dto.setMovementStatus(
                    movement.getMovementStatus().name()
            );
            rows.add(dto);
        }

        return new PageImpl<>(
                rows,
                pageable,
                movements.getTotalElements()
        );
    }
}