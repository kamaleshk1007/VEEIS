package com.sjgi.veeis.controller.api;

import com.sjgi.veeis.dto.response.ReportRowResponse;
import com.sjgi.veeis.service.ReportService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/report")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/current-month")
    public Page<ReportRowResponse> currentMonth(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "100") int size) {

        LocalDate today = LocalDate.now();

        return reportService.generateReport(
                today.minusDays(30),
                today,
                page,
                size
        );
    }

    @GetMapping("/custom")
    public Page<ReportRowResponse> customReport(

            @RequestParam LocalDate from,

            @RequestParam LocalDate to,

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "100") int size) {

        return reportService.generateReport(
                from,
                to,
                page,
                size
        );
    }
}