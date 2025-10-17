package com.marketplace.servicios.exception;

/**
 * Excepción para solicitudes malformadas o datos inválidos
 * 
 * Se lanza cuando el cliente envía datos que no cumplen
 * con las validaciones de negocio.
 */
public class BadRequestException extends RuntimeException {
    
    public BadRequestException(String message) {
        super(message);
    }
    
    public BadRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}