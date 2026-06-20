package com.inventory.smart.dto;

import java.util.Map;

public record PerformanceReportResponse(

        Map<String, Long> milRegistros,
        Map<String, Long> diezMilRegistros,
        Map<String, Long> cienMilRegistros

) {
}