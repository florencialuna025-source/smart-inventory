package com.inventory.smart.controller;

import com.inventory.smart.dto.MovimientoRequest;
import com.inventory.smart.dto.MovimientoResponse;
import com.inventory.smart.service.MovimientoService;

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
@RequestMapping("/api/movimientos")
@Tag(name = "Movimientos", description = "Registro de entradas y salidas de inventario")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un movimiento de inventario")
    @ApiResponse(
            responseCode = "201",
            description = "Movimiento registrado correctamente",
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                            name = "Salida registrada",
                            value = """
                            {
                              "id": 157,
                              "productoId": 42,
                              "tipo": "SALIDA",
                              "cantidad": 5,
                              "stockResultante": 20,
                              "motivo": "Venta al cliente #1083",
                              "fecha": "2026-06-03T14:30:00"
                            }
                            """
                    )
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Stock insuficiente",
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                            name = "Stock insuficiente",
                            value = """
                            {
                              "error": "Stock insuficiente",
                              "mensaje": "No se pueden retirar 100 unidades. Stock disponible: 20",
                              "productoId": 42,
                              "stockDisponible": 20,
                              "timestamp": "2026-06-03T14:31:00"
                            }
                            """
                    )
            )
    )
    public MovimientoResponse registrar(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del movimiento",
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Registrar salida",
                                    value = """
                                    {
                                      "productoId": 42,
                                      "tipo": "SALIDA",
                                      "cantidad": 5,
                                      "motivo": "Venta al cliente #1083"
                                    }
                                    """
                            )
                    )
            )

            @Valid @RequestBody MovimientoRequest request) {

        return movimientoService.registrar(request);
    }

    @GetMapping("/producto/{id}")
    @Operation(summary = "Obtener historial de movimientos de un producto")
    @ApiResponse(responseCode = "200", description = "Historial obtenido correctamente")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    public List<MovimientoResponse> historial(@PathVariable Long id) {

        return movimientoService.obtenerHistorial(id);

    }
}