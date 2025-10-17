package com.marketplace.servicios.entity;

/**
 * Enum ServiceType - Define los tipos de facturación para servicios
 * 
 * FIXED_PRICE: Precio fijo por el servicio completo
 * HOURLY_RATE: Precio por hora trabajada
 * QUOTE_REQUIRED: Requiere cotización personalizada
 */
public enum ServiceType {
    FIXED_PRICE("Precio Fijo", "El servicio tiene un precio fijo establecido"),
    HOURLY_RATE("Por Hora", "El servicio se cobra por hora trabajada"),
    QUOTE_REQUIRED("Cotización Requerida", "Se requiere cotización personalizada según el trabajo");

    private final String displayName;
    private final String description;

    ServiceType(String displayName, String description) {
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
     * Obtiene el tipo de servicio desde un string
     */
    public static ServiceType fromString(String type) {
        if (type == null) {
            return FIXED_PRICE; // Tipo por defecto
        }
        
        try {
            return ServiceType.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return FIXED_PRICE; // Tipo por defecto en caso de error
        }
    }

    /**
     * Verifica si es precio fijo
     */
    public boolean isFixedPrice() {
        return this == FIXED_PRICE;
    }

    /**
     * Verifica si es por hora
     */
    public boolean isHourlyRate() {
        return this == HOURLY_RATE;
    }

    /**
     * Verifica si requiere cotización
     */
    public boolean requiresQuote() {
        return this == QUOTE_REQUIRED;
    }
}