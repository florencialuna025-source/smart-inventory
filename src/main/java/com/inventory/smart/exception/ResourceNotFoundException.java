package com.inventory.smart.exception;

/**
 * Se lanza cuando no se encuentra un recurso por su ID.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String mensaje) {
        super(mensaje);
    }

}
