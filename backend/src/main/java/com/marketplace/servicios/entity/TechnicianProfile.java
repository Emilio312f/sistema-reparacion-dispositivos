package com.marketplace.servicios.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Entidad TechnicianProfile - Información adicional para usuarios técnicos
 * 
 * Contiene información específica del perfil profesional del técnico
 * incluyendo ubicación, tarifas, calificaciones y estadísticas.
 */
@Entity
@Table(name = "technician_profiles")
@EntityListeners(AuditingEntityListener.class)
public class TechnicianProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "business_name", length = 100)
    @Size(max = 100, message = "Nombre del negocio no puede exceder 100 caracteres")
    private String businessName;

    @Column(columnDefinition = "TEXT")
    @Size(max = 2000, message = "Descripción no puede exceder 2000 caracteres")
    private String description;

    @Column(name = "experience_years")
    @Min(value = 0, message = "Años de experiencia no puede ser negativo")
    @Max(value = 50, message = "Años de experiencia no puede exceder 50")
    private Integer experienceYears = 0;

    @Column(name = "hourly_rate", precision = 10, scale = 2)
    @DecimalMin(value = "0.0", message = "Tarifa por hora no puede ser negativa")
    @DecimalMax(value = "99999.99", message = "Tarifa por hora es demasiado alta")
    private BigDecimal hourlyRate;

    @Column(length = 255)
    @Size(max = 255, message = "Dirección no puede exceder 255 caracteres")
    private String address;

    @Column(length = 50)
    @Size(max = 50, message = "Ciudad no puede exceder 50 caracteres")
    private String city;

    @Column(length = 50)
    @Size(max = 50, message = "Estado no puede exceder 50 caracteres")
    private String state;

    @Column(name = "zip_code", length = 10)
    @Pattern(regexp = "^[0-9]{5,10}$", message = "Código postal debe tener entre 5 y 10 dígitos")
    private String zipCode;

    @Column(precision = 10, scale = 8)
    @DecimalMin(value = "-90.0", message = "Latitud debe estar entre -90 y 90")
    @DecimalMax(value = "90.0", message = "Latitud debe estar entre -90 y 90")
    private BigDecimal latitude;

    @Column(precision = 11, scale = 8)
    @DecimalMin(value = "-180.0", message = "Longitud debe estar entre -180 y 180")
    @DecimalMax(value = "180.0", message = "Longitud debe estar entre -180 y 180")
    private BigDecimal longitude;

    @Column(name = "is_available")
    private Boolean isAvailable = true;

    @Column(name = "profile_image_url")
    private String profileImageUrl;

    @Column(precision = 3, scale = 2)
    @DecimalMin(value = "0.0", message = "Rating no puede ser negativo")
    @DecimalMax(value = "5.0", message = "Rating no puede exceder 5.0")
    private BigDecimal rating = BigDecimal.ZERO;

    @Column(name = "total_reviews")
    @Min(value = 0, message = "Total de reseñas no puede ser negativo")
    private Integer totalReviews = 0;

    @Column(name = "total_jobs_completed")
    @Min(value = 0, message = "Total de trabajos completados no puede ser negativo")
    private Integer totalJobsCompleted = 0;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relaciones
    @OneToMany(mappedBy = "technicianProfile", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<TechnicianSpecialty> specialties = new HashSet<>();

    @OneToMany(mappedBy = "technicianProfile", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Service> services = new HashSet<>();

    // Constructores
    public TechnicianProfile() {}

    public TechnicianProfile(User user) {
        this.user = user;
    }

    // Métodos de utilidad
    public String getFullAddress() {
        StringBuilder fullAddress = new StringBuilder();
        if (address != null) fullAddress.append(address);
        if (city != null) {
            if (fullAddress.length() > 0) fullAddress.append(", ");
            fullAddress.append(city);
        }
        if (state != null) {
            if (fullAddress.length() > 0) fullAddress.append(", ");
            fullAddress.append(state);
        }
        if (zipCode != null) {
            if (fullAddress.length() > 0) fullAddress.append(" ");
            fullAddress.append(zipCode);
        }
        return fullAddress.toString();
    }

    public boolean hasLocation() {
        return latitude != null && longitude != null;
    }

    public String getDisplayName() {
        return businessName != null ? businessName : user.getFullName();
    }

    public boolean isExperienced() {
        return experienceYears != null && experienceYears >= 5;
    }

    public boolean isHighlyRated() {
        return rating != null && rating.compareTo(new BigDecimal("4.5")) >= 0 && totalReviews >= 10;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public Integer getTotalReviews() {
        return totalReviews;
    }

    public void setTotalReviews(Integer totalReviews) {
        this.totalReviews = totalReviews;
    }

    public Integer getTotalJobsCompleted() {
        return totalJobsCompleted;
    }

    public void setTotalJobsCompleted(Integer totalJobsCompleted) {
        this.totalJobsCompleted = totalJobsCompleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Set<TechnicianSpecialty> getSpecialties() {
        return specialties;
    }

    public void setSpecialties(Set<TechnicianSpecialty> specialties) {
        this.specialties = specialties;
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
        TechnicianProfile that = (TechnicianProfile) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "TechnicianProfile{" +
                "id=" + id +
                ", businessName='" + businessName + '\'' +
                ", city='" + city + '\'' +
                ", rating=" + rating +
                ", totalReviews=" + totalReviews +
                ", isAvailable=" + isAvailable +
                '}';
    }
}