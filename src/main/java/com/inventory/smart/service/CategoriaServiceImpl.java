package com.inventory.smart.service.impl;

import com.inventory.smart.dto.CategoriaRequest;
import com.inventory.smart.dto.CategoriaResponse;
import com.inventory.smart.exception.ResourceNotFoundException;
import com.inventory.smart.model.Categoria;
import com.inventory.smart.repository.CategoriaRepository;
import com.inventory.smart.service.CategoriaService;
import org.springframework.stereotype.Service;
import com.inventory.smart.exception.ConflictException;
import com.inventory.smart.repository.ProductoRepository;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public CategoriaServiceImpl(
        CategoriaRepository categoriaRepository,
        ProductoRepository productoRepository) {

    this.categoriaRepository = categoriaRepository;
    this.productoRepository = productoRepository;
}

    @Override
    public List<CategoriaResponse> obtenerTodas() {
        return categoriaRepository.findAll()
                .stream()
                .map(c -> new CategoriaResponse(
                        c.getId(),
                        c.getNombre(),
                        c.getDescripcion()))
                .toList();
    }

    @Override
    public CategoriaResponse obtenerPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion()
        );
    }

    @Override
    public CategoriaResponse crear(CategoriaRequest request) {
        Categoria categoria = new Categoria(
                null,
                request.nombre(),
                request.descripcion()
        );

        categoriaRepository.save(categoria);

        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion()
        );
    }

    @Override
    public CategoriaResponse actualizar(Long id, CategoriaRequest request) {

        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        categoria.setNombre(request.nombre());
        categoria.setDescripcion(request.descripcion());

        categoriaRepository.save(categoria);

        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion()
        );
    }

    @Override
public void eliminar(Long id) {

    if (!categoriaRepository.existsById(id)) {
        throw new ResourceNotFoundException("Categoría no encontrada");
    }

    boolean tieneProductos = productoRepository.findAll()

            .stream()

            .anyMatch(p -> p.getCategoria().getId().equals(id));

    if (tieneProductos) {
        throw new ConflictException(
                "No se puede eliminar la categoría porque tiene productos asociados.");
    }

    categoriaRepository.deleteById(id);
}
}