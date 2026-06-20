package com.inventory.smart.controller;

import com.inventory.smart.dto.ProductoRequest;
import com.inventory.smart.dto.ProductoResponse;
import com.inventory.smart.service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "Operaciones para la gestión de productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    @Operation(summary = "Obtener todos los productos")
    @ApiResponse(responseCode = "200", description = "Lista de productos obtenida correctamente")
    public List<ProductoResponse> listar() {
        return productoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un producto por ID")
    @ApiResponse(responseCode = "200", description = "Producto encontrado")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    public ProductoResponse buscarPorId(@PathVariable Long id) {
        return productoService.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear un producto")
    @ApiResponse(
            responseCode = "201",
            description = "Producto creado correctamente",
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                            name = "Producto creado",
                            value = """
                            {
                              "id": 42,
                              "nombre": "Notebook Dell XPS 15",
                              "descripcion": "Laptop de alto rendimiento",
                              "precio": 1599.99,
                              "stock": 25,
                              "categoria": {
                                "id": 1,
                                "nombre": "Electrónicos"
                              }
                            }
                            """
                    )
            )
    )
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public ProductoResponse crear(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del producto",
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Nuevo producto",
                                    value = """
                                    {
                                      "nombre": "Notebook Dell XPS 15",
                                      "descripcion": "Laptop de alto rendimiento",
                                      "precio": 1599.99,
                                      "stockInicial": 25,
                                      "categoriaId": 1
                                    }
                                    """
                            )
                    )
            )

            @Valid @RequestBody ProductoRequest request) {

        return productoService.crear(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto")
    @ApiResponse(responseCode = "200", description = "Producto actualizado")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    public ProductoResponse actualizar(@PathVariable Long id,
                                       @Valid @RequestBody ProductoRequest request) {
        return productoService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar un producto")
    @ApiResponse(responseCode = "204", description = "Producto eliminado")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    public void eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar productos por nombre")
    @ApiResponse(responseCode = "200", description = "Búsqueda realizada correctamente")
    public List<ProductoResponse> buscar(@RequestParam String texto) {
        return productoService.buscar(texto);
    }
}