package com.inventory.smart.service;

import com.inventory.smart.dto.ProductoRequest;
import com.inventory.smart.dto.ProductoResponse;

import java.util.List;

public interface ProductoService {

    List<ProductoResponse> obtenerTodos();

    ProductoResponse obtenerPorId(Long id);

    ProductoResponse crear(ProductoRequest request);

    ProductoResponse actualizar(Long id, ProductoRequest request);

    void eliminar(Long id);

    List<ProductoResponse> buscar(String texto);

    List<ProductoResponse> obtenerOrdenados(String campo, String orden);
    
     List<ProductoResponse> obtenerFiltrados(
        Long categoria,
        Double precioMin,
        Double precioMax,
        Boolean enStock
);
}