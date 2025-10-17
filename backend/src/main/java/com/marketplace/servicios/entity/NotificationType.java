package com.marketplace.servicios.entity;

/**
 * Enum NotificationType - Define los tipos de notificaciones del sistema
 * 
 * ORDER_UPDATE: Actualización de estado de orden
 * NEW_ORDER: Nueva orden recibida
 * REVIEW_RECEIVED: Nueva reseña recibida
 * SYSTEM: Notificación del sistema
 * PAYMENT: Notificación de pago
 */
public enum NotificationType {
    ORDER_UPDATE("Actualización de Orden", "Estado de la orden actualizado"),
    NEW_ORDER("Nueva Orden", "Nueva orden de servicio recibida"),
    REVIEW_RECEIVED("Nueva Reseña", "Nueva reseña recibida"),
    SYSTEM("Sistema", "Notificación del sistema"),
    PAYMENT("Pago", "Notificación relacionada con pagos");

    private final String displayName;
    private final String description;

    NotificationType(String displayName, String description) {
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
     * Obtiene el tipo de notificación desde un string
     */
    public static NotificationType fromString(String type) {
        if (type == null) {
            return SYSTEM; // Tipo por defecto
        }
        
        try {
            return NotificationType.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return SYSTEM; // Tipo por defecto en caso de error
        }
    }

    /**
     * Verifica si es una notificación de orden
     */
    public boolean isOrderRelated() {
        return this == ORDER_UPDATE || this == NEW_ORDER;
    }

    /**
     * Verifica si es una notificación de reseña
     */
    public boolean isReviewRelated() {
        return this == REVIEW_RECEIVED;
    }

    /**
     * Verifica si es una notificación de pago
     */
    public boolean isPaymentRelated() {
        return this == PAYMENT;
    }

    /**
     * Verifica si es una notificación del sistema
     */
    public boolean isSystemRelated() {
        return this == SYSTEM;
    }
}