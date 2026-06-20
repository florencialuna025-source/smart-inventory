package com.inventory.smart.service.alerta;

import com.inventory.smart.model.NivelAlerta;
import com.inventory.smart.model.Producto;

public interface AlertaStrategy {
    NivelAlerta evaluar(Producto producto);
}