package com.inventory.smart.service.alerta;
import com.inventory.smart.model.NivelAlerta;
import com.inventory.smart.model.Producto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BajaAlertaStrategy implements AlertaStrategy {

    @Value("${stock.minimo}")
    private int minimo;

    @Override
    public NivelAlerta evaluar(Producto producto) {

        if (producto.getStock() <= minimo &&
            producto.getStock() > 3) {

            return NivelAlerta.BAJO;
        }

        return NivelAlerta.NORMAL;
    }
}
