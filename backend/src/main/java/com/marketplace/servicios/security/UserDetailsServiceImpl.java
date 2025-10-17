package com.marketplace.servicios.security;

import com.marketplace.servicios.entity.User;
import com.marketplace.servicios.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio personalizado de UserDetails para Spring Security
 * 
 * Este servicio se encarga de cargar los detalles del usuario
 * desde la base de datos para el proceso de autenticación.
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Carga un usuario por su email (username en nuestro sistema)
     * Este método es llamado automáticamente por Spring Security
     * durante el proceso de autenticación.
     */
    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        
        // Buscar el usuario por email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuario no encontrado con email: " + email));
        
        // Verificar que el usuario esté activo
        if (!user.getIsActive()) {
            throw new UsernameNotFoundException(
                    "Usuario inactivo con email: " + email);
        }
        
        // Crear y retornar UserDetailsImpl
        return UserDetailsImpl.build(user);
    }
    
    /**
     * Carga un usuario por su ID
     * Útil para renovar tokens o verificar sesiones
     */
    @Transactional(readOnly = true)
    public UserDetails loadUserById(Long id) throws UsernameNotFoundException {
        
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuario no encontrado con ID: " + id));
        
        if (!user.getIsActive()) {
            throw new UsernameNotFoundException(
                    "Usuario inactivo con ID: " + id);
        }
        
        return UserDetailsImpl.build(user);
    }
    
    /**
     * Verifica si existe un usuario con el email dado
     */
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    
    /**
     * Obtiene un usuario activo por email
     */
    @Transactional(readOnly = true)
    public User getActiveUserByEmail(String email) throws UsernameNotFoundException {
        return userRepository.findByEmailAndIsActiveTrue(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuario activo no encontrado con email: " + email));
    }
}