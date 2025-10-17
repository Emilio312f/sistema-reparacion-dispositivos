package com.marketplace.servicios.exception;

/**
 * Excepción para recursos no encontrados
 * 
 * Se lanza cuando se busca un recurso que no existe
 * en la base de datos.
 */
public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}