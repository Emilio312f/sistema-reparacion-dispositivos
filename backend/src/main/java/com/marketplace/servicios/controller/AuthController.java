package com.marketplace.servicios.controller;

import com.marketplace.servicios.dto.*;
import com.marketplace.servicios.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador de autenticación
 * 
 * Maneja todos los endpoints relacionados con autenticación:
 * - Registro de usuarios
 * - Login
 * - Refresh de tokens
 * - Gestión de perfil
 */
@Tag(name = "Autenticación", description = "Endpoints para registro, login y gestión de usuarios")
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {
    
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
    
    @Autowired
    private AuthService authService;
    
    /**
     * Registro de nuevos usuarios
     */
    @Operation(summary = "Registrar nuevo usuario", 
               description = "Registra un nuevo usuario en el sistema. Disponible para roles CLIENT y TECHNICIAN.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Usuario registrado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos de registro inválidos"),
        @ApiResponse(responseCode = "409", description = "Email ya registrado")
    })
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> registerUser(
            @Parameter(description = "Datos de registro del usuario", required = true)
            @Valid @RequestBody RegisterRequest registerRequest) {
        
        logger.info("Petición de registro recibida para email: {}", registerRequest.getEmail());
        
        AuthResponse authResponse = authService.registerUser(registerRequest);
        
        return new ResponseEntity<>(authResponse, HttpStatus.CREATED);
    }
    
    /**
     * Login de usuarios existentes
     */
    @Operation(summary = "Iniciar sesión", 
               description = "Autentica un usuario existente y devuelve tokens JWT.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Login exitoso"),
        @ApiResponse(responseCode = "401", description = "Credenciales inválidas"),
        @ApiResponse(responseCode = "400", description = "Datos de login inválidos")
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(
            @Parameter(description = "Credenciales de login", required = true)
            @Valid @RequestBody LoginRequest loginRequest) {
        
        logger.info("Petición de login recibida para email: {}", loginRequest.getEmail());
        
        AuthResponse authResponse = authService.loginUser(loginRequest);
        
        return ResponseEntity.ok(authResponse);
    }
    
    /**
     * Refrescar token de acceso
     */
    @Operation(summary = "Refrescar token", 
               description = "Obtiene un nuevo token de acceso usando un refresh token válido.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Token refrescado exitosamente"),
        @ApiResponse(responseCode = "401", description = "Refresh token inválido o expirado")
    })
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refreshToken(
            @Parameter(description = "Refresh token", required = true)
            @Valid @RequestBody RefreshTokenRequest refreshTokenRequest) {
        
        logger.info("Petición de refresh token recibida");
        
        AuthResponse authResponse = authService.refreshToken(refreshTokenRequest);
        
        return ResponseEntity.ok(authResponse);
    }
    
    /**
     * Obtener perfil del usuario autenticado
     */
    @Operation(summary = "Obtener perfil del usuario", 
               description = "Obtiene la información del perfil del usuario autenticado.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Perfil obtenido exitosamente"),
        @ApiResponse(responseCode = "401", description = "Usuario no autenticado")
    })
    @GetMapping("/profile")
    @PreAuthorize("hasRole('CLIENT') or hasRole('TECHNICIAN') or hasRole('ADMIN')")
    public ResponseEntity<UserResponse> getCurrentUserProfile() {
        
        logger.info("Petición de perfil de usuario recibida");
        
        UserResponse userResponse = authService.getCurrentUserProfile();
        
        return ResponseEntity.ok(userResponse);
    }
    
    /**
     * Actualizar perfil del usuario autenticado
     */
    @Operation(summary = "Actualizar perfil del usuario", 
               description = "Actualiza la información básica del perfil del usuario autenticado.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Perfil actualizado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos de actualización inválidos"),
        @ApiResponse(responseCode = "401", description = "Usuario no autenticado")
    })
    @PutMapping("/profile")
    @PreAuthorize("hasRole('CLIENT') or hasRole('TECHNICIAN') or hasRole('ADMIN')")
    public ResponseEntity<UserResponse> updateCurrentUserProfile(
            @Parameter(description = "Datos para actualizar el perfil", required = true)
            @Valid @RequestBody UpdateProfileRequest updateProfileRequest) {
        
        logger.info("Petición de actualización de perfil recibida");
        
        UserResponse userResponse = authService.updateCurrentUserProfile(updateProfileRequest);
        
        return ResponseEntity.ok(userResponse);
    }
    
    /**
     * Cambiar contraseña del usuario autenticado
     */
    @Operation(summary = "Cambiar contraseña", 
               description = "Cambia la contraseña del usuario autenticado.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contraseña cambiada exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos de cambio de contraseña inválidos"),
        @ApiResponse(responseCode = "401", description = "Usuario no autenticado")
    })
    @PostMapping("/change-password")
    @PreAuthorize("hasRole('CLIENT') or hasRole('TECHNICIAN') or hasRole('ADMIN')")
    public ResponseEntity<MessageResponse> changePassword(
            @Parameter(description = "Datos para cambiar la contraseña", required = true)
            @Valid @RequestBody ChangePasswordRequest changePasswordRequest) {
        
        logger.info("Petición de cambio de contraseña recibida");
        
        authService.changePassword(changePasswordRequest);
        
        return ResponseEntity.ok(new MessageResponse("Contraseña cambiada exitosamente"));
    }
    
    /**
     * Validar token JWT
     */
    @Operation(summary = "Validar token", 
               description = "Valida si un token JWT es válido y devuelve información del usuario.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Token válido"),
        @ApiResponse(responseCode = "401", description = "Token inválido o expirado")
    })
    @GetMapping("/validate")
    @PreAuthorize("hasRole('CLIENT') or hasRole('TECHNICIAN') or hasRole('ADMIN')")
    public ResponseEntity<UserResponse> validateToken() {
        
        logger.info("Petición de validación de token recibida");
        
        UserResponse userResponse = authService.getCurrentUserProfile();
        
        return ResponseEntity.ok(userResponse);
    }
    
    /**
     * Logout (invalidar token) - Implementación futura
     */
    @Operation(summary = "Cerrar sesión", 
               description = "Invalida el token actual del usuario (implementación futura con blacklist).")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sesión cerrada exitosamente")
    })
    @PostMapping("/logout")
    @PreAuthorize("hasRole('CLIENT') or hasRole('TECHNICIAN') or hasRole('ADMIN')")
    public ResponseEntity<MessageResponse> logout() {
        
        logger.info("Petición de logout recibida");
        
        // TODO: Implementar blacklist de tokens para logout real
        // Por ahora solo retornamos mensaje de éxito
        
        return ResponseEntity.ok(new MessageResponse("Sesión cerrada exitosamente"));
    }
}