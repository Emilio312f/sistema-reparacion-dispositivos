package com.marketplace.servicios.entity;

/**
 * Enum OrderStatus - Define los estados posibles de una orden de servicio
 * 
 * PENDING: Orden creada, esperando respuesta del técnico
 * ACCEPTED: Técnico aceptó la orden
 * IN_PROGRESS: Trabajo en progreso
 * COMPLETED: Trabajo completado
 * CANCELLED: Orden cancelada por cliente o técnico
 * REJECTED: Técnico rechazó la orden
 */
public enum OrderStatus {
    PENDING("Pendiente", "Esperando respuesta del técnico"),
    ACCEPTED("Aceptada", "El técnico aceptó la orden"),
    IN_PROGRESS("En Progreso", "El trabajo está siendo realizado"),
    COMPLETED("Completada", "El trabajo fue completado exitosamente"),
    CANCELLED("Cancelada", "La orden fue cancelada"),
    REJECTED("Rechazada", "El técnico rechazó la orden");

    private final String displayName;
    private final String description;

    OrderStatus(String displayName, String description) {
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
     * Obtiene el estado desde un string
     */
    public static OrderStatus fromString(String status) {
        if (status == null) {
            return PENDING; // Estado por defecto
        }
        
        try {
            return OrderStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            return PENDING; // Estado por defecto en caso de error
        }
    }

    /**
     * Verifica si el estado es final (no puede cambiar)
     */
    public boolean isFinalStatus() {
        return this == COMPLETED || this == CANCELLED || this == REJECTED;
    }

    /**
     * Verifica si el estado es activo (trabajo en curso)
     */
    public boolean isActiveStatus() {
        return this == ACCEPTED || this == IN_PROGRESS;
    }

    /**
     * Verifica si se puede cancelar desde este estado
     */
    public boolean canBeCancelled() {
        return this == PENDING || this == ACCEPTED;
    }

    /**
     * Verifica si se puede marcar como completado desde este estado
     */
    public boolean canBeCompleted() {
        return this == IN_PROGRESS;
    }
}