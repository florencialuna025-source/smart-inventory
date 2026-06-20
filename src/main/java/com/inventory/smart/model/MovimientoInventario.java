package com.inventory.smart.model;

import java.time.LocalDateTime;

public class MovimientoInventario {

    private Long id;

    private Producto producto;

    private TipoMovimiento tipo;

    private int cantidad;

    private String motivo;

    private LocalDateTime fecha;

    public MovimientoInventario() {

        fecha = LocalDateTime.now();

    }

    public MovimientoInventario(Long id,
                                Producto producto,
                                TipoMovimiento tipo,
                                int cantidad,
                                String motivo) {

        this.id=id;
        this.producto=producto;
        this.tipo=tipo;
        this.cantidad=cantidad;
        this.motivo=motivo;
        this.fecha=LocalDateTime.now();

    }

    public Long getId() {
        return id;
    }

    public Producto getProducto() {
        return producto;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getMotivo() {
        return motivo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

}

