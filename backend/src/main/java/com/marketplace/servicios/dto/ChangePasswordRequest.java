package com.marketplace.servicios.dto;

import jakarta.validation.constraints.*;

/**
 * DTO para cambiar la contraseña del usuario
 * 
 * Permite cambiar la contraseña del usuario autenticado
 * validando la contraseña actual.
 */
public class ChangePasswordRequest {
    
    @NotBlank(message = "Contraseña actual es obligatoria")
    private String currentPassword;
    
    @NotBlank(message = "Nueva contraseña es obligatoria")
    @Size(min = 8, max = 50, message = "Nueva contraseña debe tener entre 8 y 50 caracteres")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).*$", 
             message = "Nueva contraseña debe contener al menos una letra minúscula, una mayúscula y un número")
    private String newPassword;
    
    @NotBlank(message = "Confirmación de nueva contraseña es obligatoria")
    private String confirmNewPassword;
    
    // Constructores
    public ChangePasswordRequest() {}
    
    public ChangePasswordRequest(String currentPassword, String newPassword, String confirmNewPassword) {
        this.currentPassword = currentPassword;
        this.newPassword = newPassword;
        this.confirmNewPassword = confirmNewPassword;
    }
    
    // Métodos de validación
    public boolean isNewPasswordConfirmed() {
        return newPassword != null && newPassword.equals(confirmNewPassword);
    }
    
    // Getters y Setters
    public String getCurrentPassword() {
        return currentPassword;
    }
    
    public void setCurrentPassword(String currentPassword) {
        this.currentPassword = currentPassword;
    }
    
    public String getNewPassword() {
        return newPassword;
    }
    
    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
    
    public String getConfirmNewPassword() {
        return confirmNewPassword;
    }
    
    public void setConfirmNewPassword(String confirmNewPassword) {
        this.confirmNewPassword = confirmNewPassword;
    }
    
    @Override
    public String toString() {
        return "ChangePasswordRequest{" +
                "currentPassword='[PROTECTED]'" +
                ", newPassword='[PROTECTED]'" +
                ", confirmNewPassword='[PROTECTED]'" +
                '}';
    }
}