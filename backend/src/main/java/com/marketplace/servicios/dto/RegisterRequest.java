package com.marketplace.servicios.dto;

import com.marketplace.servicios.entity.UserRole;
import jakarta.validation.constraints.*;

/**
 * DTO para el registro de nuevos usuarios
 * 
 * Contiene toda la información necesaria para registrar
 * un nuevo usuario en el sistema.
 */
public class RegisterRequest {
    
    @NotBlank(message = "Email es obligatorio")
    @Email(message = "Email debe tener un formato válido")
    @Size(max = 100, message = "Email no puede exceder 100 caracteres")
    private String email;
    
    @NotBlank(message = "Contraseña es obligatoria")
    @Size(min = 8, max = 50, message = "Contraseña debe tener entre 8 y 50 caracteres")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).*$", 
             message = "Contraseña debe contener al menos una letra minúscula, una mayúscula y un número")
    private String password;
    
    @NotBlank(message = "Confirmación de contraseña es obligatoria")
    private String confirmPassword;
    
    @NotBlank(message = "Nombre es obligatorio")
    @Size(min = 2, max = 50, message = "Nombre debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[A-Za-zÁáÉéÍíÓóÚúÑñ\\s]+$", message = "Nombre solo debe contener letras y espacios")
    private String firstName;
    
    @NotBlank(message = "Apellido es obligatorio")
    @Size(min = 2, max = 50, message = "Apellido debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[A-Za-zÁáÉéÍíÓóÚúÑñ\\s]+$", message = "Apellido solo debe contener letras y espacios")
    private String lastName;
    
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Teléfono debe tener un formato válido (10-15 dígitos)")
    private String phone;
    
    @NotNull(message = "Rol es obligatorio")
    private UserRole role;
    
    // Constructores
    public RegisterRequest() {}
    
    public RegisterRequest(String email, String password, String confirmPassword, 
                          String firstName, String lastName, String phone, UserRole role) {
        this.email = email;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.role = role;
    }
    
    // Métodos de validación
    public boolean isPasswordConfirmed() {
        return password != null && password.equals(confirmPassword);
    }
    
    public boolean isValidRole() {
        return role == UserRole.CLIENT || role == UserRole.TECHNICIAN;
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
    
    public String getConfirmPassword() {
        return confirmPassword;
    }
    
    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
    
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
    
    public UserRole getRole() {
        return role;
    }
    
    public void setRole(UserRole role) {
        this.role = role;
    }
    
    @Override
    public String toString() {
        return "RegisterRequest{" +
                "email='" + email + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", phone='" + phone + '\'' +
                ", role=" + role +
                '}';
    }
}