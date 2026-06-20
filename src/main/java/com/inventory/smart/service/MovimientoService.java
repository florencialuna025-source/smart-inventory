package com.inventory.smart.service;

import com.inventory.smart.dto.MovimientoRequest;
import com.inventory.smart.dto.MovimientoResponse;

import java.util.List;

public interface MovimientoService {

    MovimientoResponse registrar(MovimientoRequest request);

    List<MovimientoResponse> obtenerHistorial(Long productoId);

}