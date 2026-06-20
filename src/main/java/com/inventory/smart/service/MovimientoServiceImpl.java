package com.inventory.smart.service;

import com.inventory.smart.dto.MovimientoRequest;
import com.inventory.smart.dto.MovimientoResponse;
import com.inventory.smart.exception.InsufficientStockException;
import com.inventory.smart.exception.ResourceNotFoundException;
import com.inventory.smart.model.MovimientoInventario;
import com.inventory.smart.model.Producto;
import com.inventory.smart.model.TipoMovimiento;
import com.inventory.smart.repository.MovimientoRepository;
import com.inventory.smart.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovimientoServiceImpl implements MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final ProductoRepository productoRepository;

    public MovimientoServiceImpl(MovimientoRepository movimientoRepository,
                                 ProductoRepository productoRepository) {
        this.movimientoRepository = movimientoRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public MovimientoResponse registrar(MovimientoRequest request) {

        Producto producto = productoRepository.findById(request.productoId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Producto no encontrado con ID: " + request.productoId()));

        if (request.tipo() == TipoMovimiento.SALIDA &&
                producto.getStock() < request.cantidad()) {

            throw new InsufficientStockException(
                    "Stock insuficiente. Disponible: " + producto.getStock());
        }

        if (request.tipo() == TipoMovimiento.ENTRADA) {
            producto.incrementarStock(request.cantidad());
        } else {
            producto.decrementarStock(request.cantidad());
        }

        productoRepository.save(producto);

        MovimientoInventario movimiento = new MovimientoInventario(
                null,
                producto,
                request.tipo(),
                request.cantidad(),
                request.motivo()
        );

        movimientoRepository.save(movimiento);

        return new MovimientoResponse(
                movimiento.getId(),
                producto.getId(),
                movimiento.getTipo(),
                movimiento.getCantidad(),
                producto.getStock(),
                movimiento.getMotivo(),
                movimiento.getFecha()
        );
    }

    @Override
    public List<MovimientoResponse> obtenerHistorial(Long productoId) {

        if (!productoRepository.existsById(productoId)) {
            throw new ResourceNotFoundException(
                    "Producto no encontrado con ID: " + productoId);
        }

        return movimientoRepository.findByProducto(productoId)
                .stream()
                .map(m -> new MovimientoResponse(
                        m.getId(),
                        m.getProducto().getId(),
                        m.getTipo(),
                        m.getCantidad(),
                        m.getProducto().getStock(),
                        m.getMotivo(),
                        m.getFecha()
                ))
                .toList();
    }
}