package com.marketplace.servicios.entity;

/**
 * Enum ReviewerType - Define el tipo de usuario que hace la reseña
 * 
 * CLIENT: Cliente calificando a un técnico
 * TECHNICIAN: Técnico calificando a un cliente
 */
public enum ReviewerType {
    CLIENT("Cliente", "Reseña hecha por un cliente"),
    TECHNICIAN("Técnico", "Reseña hecha por un técnico");

    private final String displayName;
    private final String description;

    ReviewerType(String displayName, String description) {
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
     * Obtiene el tipo de reviewer desde un string
     */
    public static ReviewerType fromString(String type) {
        if (type == null) {
            return CLIENT; // Tipo por defecto
        }
        
        try {
            return ReviewerType.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return CLIENT; // Tipo por defecto en caso de error
        }
    }

    /**
     * Verifica si es una reseña de cliente
     */
    public boolean isClient() {
        return this == CLIENT;
    }

    /**
     * Verifica si es una reseña de técnico
     */
    public boolean isTechnician() {
        return this == TECHNICIAN;
    }
}