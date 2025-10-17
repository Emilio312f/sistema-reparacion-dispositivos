package com.marketplace.servicios.dto;

import jakarta.validation.constraints.*;

/**
 * DTO para actualizar el perfil del usuario
 * 
 * Permite actualizar información básica del usuario
 * como nombre, apellido y teléfono.
 */
public class UpdateProfileRequest {
    
    @Size(min = 2, max = 50, message = "Nombre debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[A-Za-zÁáÉéÍíÓóÚúÑñ\\s]*$", message = "Nombre solo debe contener letras y espacios")
    private String firstName;
    
    @Size(min = 2, max = 50, message = "Apellido debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[A-Za-zÁáÉéÍíÓóÚúÑñ\\s]*$", message = "Apellido solo debe contener letras y espacios")
    private String lastName;
    
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Teléfono debe tener un formato válido (10-15 dígitos)")
    private String phone;
    
    // Constructores
    public UpdateProfileRequest() {}
    
    public UpdateProfileRequest(String firstName, String lastName, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }
    
    // Getters y Setters
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName != null ? firstName.trim() : null;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName != null ? lastName.trim() : null;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone != null ? phone.trim() : null;
    }
    
    @Override
    public String toString() {
        return "UpdateProfileRequest{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}