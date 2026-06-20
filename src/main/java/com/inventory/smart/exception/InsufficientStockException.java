package com.inventory.smart.exception;

/**
 * Se lanza cuando se intenta retirar más stock del disponible.
 */
public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(String mensaje) {
        super(mensaje);
    }

}
