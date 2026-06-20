package com.inventory.smart.exception;

/**
 * Se lanza cuando se viola una regla de negocio.
 */
public class BusinessRuleException extends RuntimeException {

    public BusinessRuleException(String mensaje) {
        super(mensaje);
    }

}
