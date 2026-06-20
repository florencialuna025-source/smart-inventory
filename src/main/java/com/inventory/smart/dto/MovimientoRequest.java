package com.inventory.smart.dto;

import com.inventory.smart.model.TipoMovimiento;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record MovimientoRequest(

        @NotNull
        Long productoId,

        @NotNull
        TipoMovimiento tipo,

        @Min(value = 1, message = "La cantidad debe ser mayor que cero")
        int cantidad,

        String motivo

) {
}

