package com.marketplace.servicios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Aplicación principal del Marketplace de Servicios Técnicos
 * 
 * Esta aplicación Spring Boot proporciona una API REST completa para conectar
 * clientes con técnicos especializados en diversas áreas como electricidad,
 * plomería, mecánica, soldadura, carpintería, entre otros.
 * 
 * Características principales:
 * - Sistema de autenticación JWT con roles (CLIENT, TECHNICIAN, ADMIN)
 * - Gestión completa de usuarios y perfiles de técnicos
 * - Sistema de servicios y órdenes de trabajo
 * - Sistema de reseñas y calificaciones
 * - Panel administrativo con estadísticas
 * 
 * @author Marketplace Team
 * @version 1.0
 */
@SpringBootApplication
@EnableJpaAuditing
public class MarketplaceServiciosApplication {

    public static void main(String[] args) {
        SpringApplication.run(MarketplaceServiciosApplication.class, args);
    }
}