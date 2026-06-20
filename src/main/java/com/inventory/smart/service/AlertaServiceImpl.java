package com.inventory.smart.service;

import com.inventory.smart.config.StockConfig;
import com.inventory.smart.dto.AlertaStockResponse;
import com.inventory.smart.repository.ProductoRepository;
import com.inventory.smart.service.alerta.AlertaContext;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertaServiceImpl implements AlertaService {

    private final ProductoRepository productoRepository;
    private final AlertaContext alertaContext;
    private final StockConfig stockConfig;

    public AlertaServiceImpl(ProductoRepository productoRepository,
                             AlertaContext alertaContext,
                             StockConfig stockConfig) {

        this.productoRepository = productoRepository;
        this.alertaContext = alertaContext;
        this.stockConfig = stockConfig;
    }

    @Override
    public List<AlertaStockResponse> obtenerAlertas() {

        return productoRepository.findAll()
                .stream()
                .map(p -> new AlertaStockResponse(
                        p.getId(),
                        p.getNombre(),
                        p.getStock(),
                        alertaContext.evaluar(p)
                ))
                .toList();
    }
}