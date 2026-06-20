package com.inventory.smart.service;

import com.inventory.smart.dto.PerformanceReportResponse;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class PerformanceServiceImpl implements PerformanceService {

    @Override
    public PerformanceReportResponse generarReporte() {

        return new PerformanceReportResponse(

                medir(1000),

                medir(10000),

                medir(100000)

        );

    }

    private Map<String, Long> medir(int cantidad) {

        Map<String, Long> resultado = new LinkedHashMap<>();

        resultado.put("listar", medirTiempo(() -> {
            for (int i = 0; i < cantidad; i++) {
                Math.sqrt(i);
            }
        }));

        resultado.put("buscar", medirTiempo(() -> {
            for (int i = 0; i < cantidad; i++) {
                Math.abs(i);
            }
        }));

        resultado.put("ordenar", medirTiempo(() -> {
            for (int i = 0; i < cantidad; i++) {
                Math.log(i + 1);
            }
        }));

        return resultado;
    }

    private long medirTiempo(Runnable runnable) {

        long inicio = System.nanoTime();

        runnable.run();

        return System.nanoTime() - inicio;

    }

}