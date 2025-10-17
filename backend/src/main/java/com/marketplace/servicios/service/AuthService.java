package com.marketplace.servicios.service;

import com.marketplace.servicios.dto.*;
import com.marketplace.servicios.entity.User;
import com.marketplace.servicios.entity.UserRole;
import com.marketplace.servicios.exception.BadRequestException;
import com.marketplace.servicios.exception.ResourceNotFoundException;
import com.marketplace.servicios.repository.UserRepository;
import com.marketplace.servicios.security.JwtUtils;
import com.marketplace.servicios.security.UserDetailsImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio de autenticación
 * 
 * Maneja el registro, login y gestión de tokens JWT.
 * Incluye validaciones de negocio y conversiones de DTOs.
 */
@Service
@Transactional
public class AuthService {
    
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    /**
     * Registra un nuevo usuario en el sistema
     */
    public AuthResponse registerUser(RegisterRequest registerRequest) {
        logger.info("Iniciando registro de usuario: {}", registerRequest.getEmail());
        
        // Validar que las contraseñas coincidan
        if (!registerRequest.isPasswordConfirmed()) {
            throw new BadRequestException("Las contraseñas no coinciden");
        }
        
        // Validar que el rol sea válido para registro público
        if (!registerRequest.isValidRole()) {
            throw new BadRequestException("Rol no válido para registro público");
        }
        
        // Verificar que el email no esté en uso
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new BadRequestException("El email ya está registrado: " + registerRequest.getEmail());
        }
        
        // Crear nuevo usuario
        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setPhone(registerRequest.getPhone());
        user.setRole(registerRequest.getRole());
        user.setIsActive(true);
        user.setEmailVerified(false); // Requerirá verificación por email
        
        // Guardar usuario
        User savedUser = userRepository.save(user);
        logger.info("Usuario registrado exitosamente: {}", savedUser.getEmail());
        
        // Generar tokens
        String jwt = jwtUtils.generateTokenFromUsername(savedUser.getEmail());
        String refreshToken = jwtUtils.generateRefreshToken(savedUser.getEmail());
        
        // Crear respuesta
        return createAuthResponse(savedUser, jwt, refreshToken);
    }
    
    /**
     * Autentica un usuario existente
     */
    public AuthResponse loginUser(LoginRequest loginRequest) {
        logger.info("Iniciando login de usuario: {}", loginRequest.getEmail());
        
        // Verificar que el usuario existe y está activo
        User user = userRepository.findByEmailAndIsActiveTrue(loginRequest.getEmail())
                .orElseThrow(() -> new BadRequestException("Credenciales inválidas"));
        
        // Autenticar con Spring Security
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );
        
        // Establecer autenticación en el contexto
        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        // Generar tokens
        String jwt = jwtUtils.generateJwtToken(authentication);
        String refreshToken = jwtUtils.generateRefreshToken(user.getEmail());
        
        logger.info("Usuario autenticado exitosamente: {}", user.getEmail());
        
        // Crear respuesta
        return createAuthResponse(user, jwt, refreshToken);
    }
    
    /**
     * Refresca el token de acceso usando un refresh token
     */
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        logger.info("Refrescando token de acceso");
        
        String refreshToken = request.getRefreshToken();
        
        // Validar el refresh token
        if (!jwtUtils.validateJwtToken(refreshToken)) {
            throw new BadRequestException("Refresh token inválido o expirado");
        }
        
        // Obtener usuario del token
        String email = jwtUtils.getUserNameFromJwtToken(refreshToken);
        User user = userRepository.findByEmailAndIsActiveTrue(email)
                .orElseThrow(() -> new BadRequestException("Usuario no encontrado o inactivo"));
        
        // Generar nuevo token de acceso
        String newAccessToken = jwtUtils.generateTokenFromUsername(user.getEmail());
        String newRefreshToken = jwtUtils.generateRefreshToken(user.getEmail());
        
        logger.info("Token refrescado exitosamente para usuario: {}", user.getEmail());
        
        return createAuthResponse(user, newAccessToken, newRefreshToken);
    }
    
    /**
     * Obtiene el perfil del usuario autenticado
     */
    @Transactional(readOnly = true)
    public UserResponse getCurrentUserProfile() {
        User user = getCurrentAuthenticatedUser();
        return convertToUserResponse(user);
    }
    
    /**
     * Actualiza el perfil del usuario autenticado
     */
    public UserResponse updateCurrentUserProfile(UpdateProfileRequest request) {
        User user = getCurrentAuthenticatedUser();
        
        logger.info("Actualizando perfil de usuario: {}", user.getEmail());
        
        // Actualizar campos permitidos
        if (request.getFirstName() != null) {
            user.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            user.setLastName(request.getLastName());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }
        
        // Guardar cambios
        User updatedUser = userRepository.save(user);
        
        logger.info("Perfil actualizado exitosamente para usuario: {}", updatedUser.getEmail());
        
        return convertToUserResponse(updatedUser);
    }
    
    /**
     * Cambia la contraseña del usuario autenticado
     */
    public void changePassword(ChangePasswordRequest request) {
        User user = getCurrentAuthenticatedUser();
        
        logger.info("Cambiando contraseña para usuario: {}", user.getEmail());
        
        // Verificar contraseña actual
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new BadRequestException("Contraseña actual incorrecta");
        }
        
        // Verificar que las nuevas contraseñas coincidan
        if (!request.getNewPassword().equals(request.getConfirmNewPassword())) {
            throw new BadRequestException("Las nuevas contraseñas no coinciden");
        }
        
        // Actualizar contraseña
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        
        logger.info("Contraseña cambiada exitosamente para usuario: {}", user.getEmail());
    }
    
    // =========================================================================
    // MÉTODOS PRIVADOS DE UTILIDAD
    // =========================================================================
    
    /**
     * Obtiene el usuario actualmente autenticado
     */
    private User getCurrentAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new BadRequestException("Usuario no autenticado");
        }
        
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        
        return userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
    }
    
    /**
     * Crea una respuesta de autenticación
     */
    private AuthResponse createAuthResponse(User user, String accessToken, String refreshToken) {
        return new AuthResponse(
                accessToken,
                refreshToken,
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhone(),
                user.getRole(),
                user.getIsActive(),
                user.getEmailVerified()
        );
    }
    
    /**
     * Convierte User entity a UserResponse DTO
     */
    private UserResponse convertToUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhone(),
                user.getRole(),
                user.getIsActive(),
                user.getEmailVerified(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}