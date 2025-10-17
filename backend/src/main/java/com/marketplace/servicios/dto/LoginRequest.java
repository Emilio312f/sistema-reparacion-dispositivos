package com.marketplace.servicios.dto;

import jakarta.validation.constraints.*;

/**
 * DTO para el login de usuarios
 * 
 * Contiene las credenciales necesarias para autenticar
 * un usuario en el sistema.
 */
public class LoginRequest {
    
    @NotBlank(message = "Email es obligatorio")
    @Email(message = "Email debe tener un formato válido")
    @Size(max = 100, message = "Email no puede exceder 100 caracteres")
    private String email;
    
    @NotBlank(message = "Contraseña es obligatoria")
    @Size(min = 1, max = 50, message = "Contraseña debe tener entre 1 y 50 caracteres")
    private String password;
    
    // Constructores
    public LoginRequest() {}
    
    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }
    
    // Getters y Setters
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email != null ? email.toLowerCase().trim() : null;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    @Override
    public String toString() {
        return "LoginRequest{" +
                "email='" + email + '\'' +
                '}'; // No incluir password en toString por seguridad
    }
}