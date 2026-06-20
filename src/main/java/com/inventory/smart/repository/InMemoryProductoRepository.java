package com.inventory.smart.repository;

import com.inventory.smart.model.Producto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Repository
public class InMemoryProductoRepository
        extends GenericInMemoryRepository<Producto, Long>
        implements ProductoRepository {

    @Override
    public List<Producto> findByCategoria(Long categoriaId) {

        return dataStore.values()
                .stream()
                .filter(p -> p.getCategoria().getId().equals(categoriaId))
                .toList();
    }

    @Override
    public List<Producto> buscarPorNombre(String texto) {

        String lower = texto.toLowerCase();

        return dataStore.values()
                .stream()
                .filter(p -> p.getNombre().toLowerCase().contains(lower))
                .toList();
    }

    @Override
    public List<Producto> obtenerOrdenados(String campo, String orden) {

        List<Producto> productos = new ArrayList<>(dataStore.values());

        Comparator<Producto> comparator;

        switch (campo.toLowerCase()) {

            case "precio":
                comparator = Comparator.comparing(Producto::getPrecio);
                break;

            case "stock":
                comparator = Comparator.comparing(Producto::getStock);
                break;

            case "nombre":
            default:
                comparator = Comparator.comparing(Producto::getNombre);
                break;
        }

        if ("desc".equalsIgnoreCase(orden)) {
            comparator = comparator.reversed();
        }

        productos.sort(comparator);

        return productos;
    }
}