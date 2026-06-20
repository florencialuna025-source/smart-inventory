package com.inventory.smart.service;

import com.inventory.smart.dto.CategoriaResponse;
import com.inventory.smart.dto.ProductoRequest;
import com.inventory.smart.dto.ProductoResponse;
import com.inventory.smart.exception.ResourceNotFoundException;
import com.inventory.smart.model.Categoria;
import com.inventory.smart.model.Producto;
import com.inventory.smart.repository.CategoriaRepository;
import com.inventory.smart.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository,
                               CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    private CategoriaResponse convertirCategoria(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion()
        );
    }

    private ProductoResponse convertirAResponse(Producto producto) {
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                convertirCategoria(producto.getCategoria())
        );
    }

    @Override
    public List<ProductoResponse> obtenerTodos() {
        return productoRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    @Override
    public ProductoResponse obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producto no encontrado con ID: " + id));

        return convertirAResponse(producto);
    }

    @Override
    public ProductoResponse crear(ProductoRequest request) {

        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Categoría no encontrada con ID: " + request.categoriaId()));

        Producto producto = new Producto(
                null,
                request.nombre(),
                request.descripcion(),
                request.precio(),
                categoria,
                request.stockInicial()
        );

        productoRepository.save(producto);

        return convertirAResponse(producto);
    }

    @Override
    public ProductoResponse actualizar(Long id, ProductoRequest request) {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producto no encontrado con ID: " + id));

        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Categoría no encontrada con ID: " + request.categoriaId()));

        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setCategoria(categoria);

        productoRepository.save(producto);

        return convertirAResponse(producto);
    }

    @Override
    public void eliminar(Long id) {

        if (!productoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto no encontrado con ID: " + id);
        }

        productoRepository.deleteById(id);
    }

    @Override
    public List<ProductoResponse> buscar(String texto) {
        return productoRepository.buscarPorNombre(texto)
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }
   
    @Override
public List<ProductoResponse> obtenerOrdenados(String campo, String orden) {

    return productoRepository.obtenerOrdenados(campo, orden)
            .stream()
            .map(this::convertirAResponse)
            .toList();
}

     @Override
public List<ProductoResponse> obtenerFiltrados(
        Long categoria,
        Double precioMin,
        Double precioMax,
        Boolean enStock) {

    return productoRepository.findAll()

            .stream()

            .filter(p -> categoria == null ||
                    p.getCategoria().getId().equals(categoria))

            .filter(p -> precioMin == null ||
                    p.getPrecio() >= precioMin)

            .filter(p -> precioMax == null ||
                    p.getPrecio() <= precioMax)

            .filter(p -> enStock == null ||
                    (enStock ? p.getStock() > 0 : p.getStock() == 0))

            .map(this::convertirAResponse)

            .toList();
}
}