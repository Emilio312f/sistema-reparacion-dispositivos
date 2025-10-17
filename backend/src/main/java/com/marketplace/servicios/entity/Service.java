package com.marketplace.servicios.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Entidad Service - Representa los servicios ofrecidos por técnicos
 * 
 * Define los servicios específicos que cada técnico puede ofrecer
 * con precios, descripciones y tipos de facturación.
 */
@Entity
@Table(name = "services")
@EntityListeners(AuditingEntityListener.class)
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_profile_id", nullable = false)
    private TechnicianProfile technicianProfile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "specialty_id", nullable = false)
    private Specialty specialty;

    @Column(nullable = false, length = 100)
    @NotBlank(message = "Título del servicio es obligatorio")
    @Size(max = 100, message = "Título no puede exceder 100 caracteres")
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    @NotBlank(message = "Descripción del servicio es obligatoria")
    @Size(max = 2000, message = "Descripción no puede exceder 2000 caracteres")
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    @NotNull(message = "Precio es obligatorio")
    @DecimalMin(value = "0.0", message = "Precio no puede ser negativo")
    @DecimalMax(value = "999999.99", message = "Precio es demasiado alto")
    private BigDecimal price;

    @Column(name = "estimated_duration_hours")
    @Min(value = 1, message = "Duración estimada debe ser al menos 1 hora")
    @Max(value = 240, message = "Duración estimada no puede exceder 240 horas")
    private Integer estimatedDurationHours;

    @Enumerated(EnumType.STRING)
    @Column(name = "service_type", nullable = false)
    private ServiceType serviceType = ServiceType.FIXED_PRICE;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "images_urls", columnDefinition = "JSON")
    private String imagesUrls; // JSON string con URLs de imágenes

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relaciones
    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<ServiceOrder> orders = new HashSet<>();

    // Constructores
    public Service() {}

    public Service(TechnicianProfile technicianProfile, Specialty specialty, String title, 
                  String description, BigDecimal price, ServiceType serviceType) {
        this.technicianProfile = technicianProfile;
        this.specialty = specialty;
        this.title = title;
        this.description = description;
        this.price = price;
        this.serviceType = serviceType;
    }

    // Métodos de utilidad
    public boolean isFixedPrice() {
        return serviceType == ServiceType.FIXED_PRICE;
    }

    public boolean isHourlyRate() {
        return serviceType == ServiceType.HOURLY_RATE;
    }

    public boolean requiresQuote() {
        return serviceType == ServiceType.QUOTE_REQUIRED;
    }

    public String getFormattedPrice() {
        if (price == null) return "N/A";
        
        switch (serviceType) {
            case FIXED_PRICE:
                return "$" + price.toString();
            case HOURLY_RATE:
                return "$" + price.toString() + "/hora";
            case QUOTE_REQUIRED:
                return "Cotización requerida";
            default:
                return "$" + price.toString();
        }
    }

    public String getTechnicianName() {
        return technicianProfile != null ? technicianProfile.getDisplayName() : "N/A";
    }

    public String getSpecialtyName() {
        return specialty != null ? specialty.getName() : "N/A";
    }

    public int getOrdersCount() {
        return orders.size();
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getEstimatedDurationHours() {
        return estimatedDurationHours;
    }

    public void setEstimatedDurationHours(Integer estimatedDurationHours) {
        this.estimatedDurationHours = estimatedDurationHours;
    }

    public ServiceType getServiceType() {
        return serviceType;
    }

    public void setServiceType(ServiceType serviceType) {
        this.serviceType = serviceType;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public String getImagesUrls() {
        return imagesUrls;
    }

    public void setImagesUrls(String imagesUrls) {
        this.imagesUrls = imagesUrls;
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

    public Set<ServiceOrder> getOrders() {
        return orders;
    }

    public void setOrders(Set<ServiceOrder> orders) {
        this.orders = orders;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Service service = (Service) obj;
        return id != null && id.equals(service.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Service{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", serviceType=" + serviceType +
                ", isActive=" + isActive +
                '}';
    }
}