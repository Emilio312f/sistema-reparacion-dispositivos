package com.marketplace.servicios.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Entidad Specialty - Representa las especialidades técnicas disponibles
 * 
 * Define las diferentes áreas de especialización como electricidad,
 * plomería, mecánica, soldadura, etc.
 */
@Entity
@Table(name = "specialties")
@EntityListeners(AuditingEntityListener.class)
public class Specialty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    @NotBlank(message = "Nombre de especialidad es obligatorio")
    @Size(max = 50, message = "Nombre no puede exceder 50 caracteres")
    private String name;

    @Column(columnDefinition = "TEXT")
    @Size(max = 1000, message = "Descripción no puede exceder 1000 caracteres")
    private String description;

    @Column(name = "icon_url")
    private String iconUrl;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Relaciones
    @OneToMany(mappedBy = "specialty", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<TechnicianSpecialty> technicianSpecialties = new HashSet<>();

    @OneToMany(mappedBy = "specialty", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Service> services = new HashSet<>();

    // Constructores
    public Specialty() {}

    public Specialty(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Specialty(String name, String description, String iconUrl) {
        this.name = name;
        this.description = description;
        this.iconUrl = iconUrl;
    }

    // Métodos de utilidad
    public int getTechniciansCount() {
        return technicianSpecialties.size();
    }

    public int getServicesCount() {
        return services.size();
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIconUrl() {
        return iconUrl;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Set<TechnicianSpecialty> getTechnicianSpecialties() {
        return technicianSpecialties;
    }

    public void setTechnicianSpecialties(Set<TechnicianSpecialty> technicianSpecialties) {
        this.technicianSpecialties = technicianSpecialties;
    }

    public Set<Service> getServices() {
        return services;
    }

    public void setServices(Set<Service> services) {
        this.services = services;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Specialty specialty = (Specialty) obj;
        return id != null && id.equals(specialty.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Specialty{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}