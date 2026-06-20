package com.inventory.smart.service.alerta;

import com.inventory.smart.model.NivelAlerta;
import com.inventory.smart.model.Producto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CriticaAlertaStrategy implements AlertaStrategy {

    @Value("${stock.critico}")
    private int critico;

    @Override
    public NivelAlerta evaluar(Producto producto) {

        if (producto.getStock() <= critico) {
            return NivelAlerta.CRITICO;
        }

        return NivelAlerta.NORMAL;
    }
}