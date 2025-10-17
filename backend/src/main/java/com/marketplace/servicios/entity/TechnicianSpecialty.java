package com.marketplace.servicios.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Entidad TechnicianSpecialty - Relación many-to-many entre técnicos y especialidades
 * 
 * Permite que un técnico tenga múltiples especialidades y una especialidad
 * pueda ser ofrecida por múltiples técnicos.
 */
@Entity
@Table(name = "technician_specialties",
       uniqueConstraints = @UniqueConstraint(columnNames = {"technician_profile_id", "specialty_id"}))
@EntityListeners(AuditingEntityListener.class)
public class TechnicianSpecialty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_profile_id", nullable = false)
    private TechnicianProfile technicianProfile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "specialty_id", nullable = false)
    private Specialty specialty;

    @Column(name = "is_primary")
    private Boolean isPrimary = false;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Constructores
    public TechnicianSpecialty() {}

    public TechnicianSpecialty(TechnicianProfile technicianProfile, Specialty specialty) {
        this.technicianProfile = technicianProfile;
        this.specialty = specialty;
    }

    public TechnicianSpecialty(TechnicianProfile technicianProfile, Specialty specialty, Boolean isPrimary) {
        this.technicianProfile = technicianProfile;
        this.specialty = specialty;
        this.isPrimary = isPrimary;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TechnicianProfile getTechnicianProfile() {
        return technicianProfile;
    }

    public void setTechnicianProfile(TechnicianProfile technicianProfile) {
        this.technicianProfile = technicianProfile;
    }

    public Specialty getSpecialty() {
        return specialty;
    }

    public void setSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }

    public Boolean getIsPrimary() {
        return isPrimary;
    }

    public void setIsPrimary(Boolean isPrimary) {
        this.isPrimary = isPrimary;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TechnicianSpecialty that = (TechnicianSpecialty) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "TechnicianSpecialty{" +
                "id=" + id +
                ", isPrimary=" + isPrimary +
                '}';
    }
}