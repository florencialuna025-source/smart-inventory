package com.inventory.smart.service.alerta;
import com.inventory.smart.model.NivelAlerta;
import com.inventory.smart.model.Producto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AlertaContext {

    private final List<AlertaStrategy> strategies;

    public AlertaContext(List<AlertaStrategy> strategies) {
        this.strategies = strategies;
    }

    public NivelAlerta evaluar(Producto producto) {

        NivelAlerta resultado = NivelAlerta.NORMAL;

        for (AlertaStrategy strategy : strategies) {
            NivelAlerta nivel = strategy.evaluar(producto);

            if (nivel == NivelAlerta.CRITICO) {
                return NivelAlerta.CRITICO;
            }

            if (nivel == NivelAlerta.BAJO) {
                resultado = NivelAlerta.BAJO;
            }
        }

        return resultado;
    }
}
