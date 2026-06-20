package com.inventory.smart.repository;

import com.inventory.smart.model.MovimientoInventario;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InMemoryMovimientoRepository
        extends GenericInMemoryRepository<MovimientoInventario,Long>
        implements MovimientoRepository{

    @Override
    public List<MovimientoInventario> findByProducto(Long productoId) {

        return dataStore.values()

                .stream()

                .filter(m -> m.getProducto().getId().equals(productoId))

                .toList();

    }

}
