package com.inventory.smart.dto;

import com.inventory.smart.model.NivelAlerta;

public record AlertaStockResponse(

        Long productoId,
        String nombreProducto,
        int stockActual,
        NivelAlerta nivel

) {} 