package com.marketplace.servicios.security;

import com.marketplace.servicios.entity.User;
import com.marketplace.servicios.entity.UserRole;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.Objects;

/**
 * Implementación personalizada de UserDetails para Spring Security
 * 
 * Esta clase adapta nuestra entidad User para que funcione con
 * el sistema de autenticación de Spring Security.
 */
public class UserDetailsImpl implements UserDetails {
    
    private static final long serialVersionUID = 1L;
    
    private Long id;
    private String username;
    private String email;
    private String password;
    private UserRole role;
    private boolean isActive;
    private boolean emailVerified;
    
    public UserDetailsImpl(Long id, String username, String email, String password, 
                          UserRole role, boolean isActive, boolean emailVerified) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
        this.emailVerified = emailVerified;
    }
    
    /**
     * Factory method para crear UserDetailsImpl desde User entity
     */
    public static UserDetailsImpl build(User user) {
        return new UserDetailsImpl(
                user.getId(),
                user.getEmail(), // Usamos email como username
                user.getEmail(),
                user.getPassword(),
                user.getRole(),
                user.getIsActive(),
                user.getEmailVerified()
        );
    }
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Convertimos el rol del usuario en una autoridad de Spring Security
        String authority = "ROLE_" + role.name();
        return Collections.singletonList(new SimpleGrantedAuthority(authority));
    }
    
    @Override
    public String getPassword() {
        return password;
    }
    
    @Override
    public String getUsername() {
        return username; // En nuestro caso es el email
    }
    
    @Override
    public boolean isAccountNonExpired() {
        return true; // Por ahora no manejamos expiración de cuentas
    }
    
    @Override
    public boolean isAccountNonLocked() {
        return isActive; // La cuenta no está bloqueada si está activa
    }
    
    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Por ahora no manejamos expiración de credenciales
    }
    
    @Override
    public boolean isEnabled() {
        return isActive && emailVerified; // Usuario habilitado si está activo y email verificado
    }
    
    // Getters adicionales
    public Long getId() {
        return id;
    }
    
    public String getEmail() {
        return email;
    }
    
    public UserRole getRole() {
        return role;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public boolean isEmailVerified() {
        return emailVerified;
    }
    
    /**
     * Métodos de utilidad para verificar roles
     */
    public boolean isAdmin() {
        return role == UserRole.ADMIN;
    }
    
    public boolean isTechnician() {
        return role == UserRole.TECHNICIAN;
    }
    
    public boolean isClient() {
        return role == UserRole.CLIENT;
    }
    
    /**
     * Verifica si el usuario tiene una autoridad específica
     */
    public boolean hasAuthority(String authority) {
        return getAuthorities().stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals(authority));
    }
    
    /**
     * Verifica si el usuario tiene un rol específico
     */
    public boolean hasRole(UserRole userRole) {
        return this.role == userRole;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserDetailsImpl that = (UserDetailsImpl) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "UserDetailsImpl{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", role=" + role +
                ", isActive=" + isActive +
                ", emailVerified=" + emailVerified +
                '}';
    }
}