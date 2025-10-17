package com.marketplace.servicios.entity;

/**
 * Enum UserRole - Define los roles de usuario en el sistema
 * 
 * CLIENT: Usuarios que buscan y contratan servicios técnicos
 * TECHNICIAN: Profesionales que ofrecen servicios especializados
 * ADMIN: Administradores del sistema con acceso completo
 */
public enum UserRole {
    CLIENT("Cliente", "Usuario que busca servicios técnicos"),
    TECHNICIAN("Técnico", "Profesional que ofrece servicios especializados"),
    ADMIN("Administrador", "Administrador del sistema");

    private final String displayName;
    private final String description;

    UserRole(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Obtiene el rol desde un string
     */
    public static UserRole fromString(String role) {
        if (role == null) {
            return CLIENT; // Rol por defecto
        }
        
        try {
            return UserRole.valueOf(role.toUpperCase());
        } catch (IllegalArgumentException e) {
            return CLIENT; // Rol por defecto en caso de error
        }
    }

    /**
     * Verifica si el rol es de administrador
     */
    public boolean isAdmin() {
        return this == ADMIN;
    }

    /**
     * Verifica si el rol es de técnico
     */
    public boolean isTechnician() {
        return this == TECHNICIAN;
    }

    /**
     * Verifica si el rol es de cliente
     */
    public boolean isClient() {
        return this == CLIENT;
    }
}