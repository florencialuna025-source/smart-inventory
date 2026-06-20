package com.inventory.smart.model;

import java.util.concurrent.atomic.AtomicInteger;

public class Producto {

    private Long id;
    private String nombre;
    private String descripcion;
    private double precio;
    private Categoria categoria;


    private AtomicInteger stock;

    public Producto() {
        stock = new AtomicInteger();
    }

    public Producto(Long id,
                    String nombre,
                    String descripcion,
                    double precio,
                    Categoria categoria,
                    int stockInicial) {

        this.id=id;
        this.nombre=nombre;
        this.descripcion=descripcion;
        this.precio=precio;
        this.categoria=categoria;

        this.stock=new AtomicInteger(stockInicial);

    }

    public int incrementarStock(int cantidad){

        return stock.addAndGet(cantidad);

    }

    public int decrementarStock(int cantidad){

        return stock.addAndGet(-cantidad);

    }

    public int getStock(){

        return stock.get();

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id=id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre=nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion=descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio=precio;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria=categoria;
    }

}
