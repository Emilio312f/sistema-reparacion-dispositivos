package com.marketplace.servicios.entity;

/**
 * Enum PaymentStatus - Define los estados de pago de una orden
 * 
 * PENDING: Pago pendiente
 * PAID: Pagado
 * REFUNDED: Reembolsado
 */
public enum PaymentStatus {
    PENDING("Pendiente", "El pago está pendiente"),
    PAID("Pagado", "El pago fue completado exitosamente"),
    REFUNDED("Reembolsado", "El pago fue reembolsado");

    private final String displayName;
    private final String description;

    PaymentStatus(String displayName, String description) {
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
     * Obtiene el estado de pago desde un string
     */
    public static PaymentStatus fromString(String status) {
        if (status == null) {
            return PENDING; // Estado por defecto
        }
        
        try {
            return PaymentStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            return PENDING; // Estado por defecto en caso de error
        }
    }

    /**
     * Verifica si el pago está completado
     */
    public boolean isPaid() {
        return this == PAID;
    }

    /**
     * Verifica si el pago está pendiente
     */
    public boolean isPending() {
        return this == PENDING;
    }

    /**
     * Verifica si fue reembolsado
     */
    public boolean isRefunded() {
        return this == REFUNDED;
    }
}