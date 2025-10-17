package com.marketplace.servicios.dto;

import jakarta.validation.constraints.*;

/**
 * DTO para refrescar el token JWT
 * 
 * Permite obtener un nuevo token de acceso usando
 * un refresh token válido.
 */
public class RefreshTokenRequest {
    
    @NotBlank(message = "Refresh token es obligatorio")
    private String refreshToken;
    
    // Constructores
    public RefreshTokenRequest() {}
    
    public RefreshTokenRequest(String refreshToken) {
        this.refreshToken = refreshToken;
    }
    
    // Getters y Setters
    public String getRefreshToken() {
        return refreshToken;
    }
    
    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
    
    @Override
    public String toString() {
        return "RefreshTokenRequest{refreshToken='[PROTECTED]'}";
    }
}