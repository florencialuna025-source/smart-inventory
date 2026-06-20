package com.inventory.smart.dto;

import java.time.LocalDateTime;

import com.inventory.smart.model.TipoMovimiento;

public record MovimientoResponse(

        Long id,
        Long productoId,
        TipoMovimiento tipo,
        int cantidad,
        int stockResultante,
        String motivo,
        LocalDateTime fecha

) {
}

