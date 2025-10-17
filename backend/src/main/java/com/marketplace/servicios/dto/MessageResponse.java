package com.marketplace.servicios.dto;

/**
 * DTO para respuestas simples con mensaje
 * 
 * Utilizado para operaciones que solo necesitan
 * confirmar éxito con un mensaje.
 */
public class MessageResponse {
    
    private String message;
    
    // Constructores
    public MessageResponse() {}
    
    public MessageResponse(String message) {
        this.message = message;
    }
    
    // Getters y Setters
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    @Override
    public String toString() {
        return "MessageResponse{" +
                "message='" + message + '\'' +
                '}';
    }
}