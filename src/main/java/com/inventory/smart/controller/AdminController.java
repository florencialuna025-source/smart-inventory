package com.inventory.smart.controller;

import com.inventory.smart.dto.PerformanceReportResponse;
import com.inventory.smart.service.PerformanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Administración")
public class AdminController {

    private final PerformanceService performanceService;

    public AdminController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }

    @GetMapping("/performance-report")
    @Operation(summary = "Generar reporte de rendimiento")
    public PerformanceReportResponse generarReporte() {

        return performanceService.generarReporte();

    }

}
