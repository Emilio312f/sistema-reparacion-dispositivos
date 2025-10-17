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
 * Entidad ServiceOrder - Representa las órdenes de servicio
 * 
 * Gestiona las solicitudes de servicio entre clientes y técnicos,
 * incluyendo estado, precios y notas del proceso.
 */
@Entity
@Table(name = "service_orders")
@EntityListeners(AuditingEntityListener.class)
public class ServiceOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private User client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_id", nullable = false)
    private Service service;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_id", nullable = false)
    private User technician;

    @Column(name = "order_number", nullable = false, unique = true, length = 50)
    @NotBlank(message = "Número de orden es obligatorio")
    private String orderNumber;

    @Column(nullable = false, length = 100)
    @NotBlank(message = "Título de la orden es obligatorio")
    @Size(max = 100, message = "Título no puede exceder 100 caracteres")
    private String title;

    @Column(columnDefinition = "TEXT")
    @Size(max = 2000, message = "Descripción no puede exceder 2000 caracteres")
    private String description;

    @Column(nullable = false)
    @NotBlank(message = "Dirección es obligatoria")
    @Size(max = 255, message = "Dirección no puede exceder 255 caracteres")
    private String address;

    @Column(nullable = false, length = 50)
    @NotBlank(message = "Ciudad es obligatoria")
    @Size(max = 50, message = "Ciudad no puede exceder 50 caracteres")
    private String city;

    @Column(length = 50)
    @Size(max = 50, message = "Estado no puede exceder 50 caracteres")
    private String state;

    @Column(name = "zip_code", length = 10)
    @Pattern(regexp = "^[0-9]{5,10}$", message = "Código postal debe tener entre 5 y 10 dígitos")
    private String zipCode;

    @Column(name = "scheduled_date")
    private LocalDateTime scheduledDate;

    @Column(name = "estimated_price", precision = 10, scale = 2)
    @DecimalMin(value = "0.0", message = "Precio estimado no puede ser negativo")
    private BigDecimal estimatedPrice;

    @Column(name = "final_price", precision = 10, scale = 2)
    @DecimalMin(value = "0.0", message = "Precio final no puede ser negativo")
    private BigDecimal finalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    @Column(name = "client_notes", columnDefinition = "TEXT")
    @Size(max = 1000, message = "Notas del cliente no pueden exceder 1000 caracteres")
    private String clientNotes;

    @Column(name = "technician_notes", columnDefinition = "TEXT")
    @Size(max = 1000, message = "Notas del técnico no pueden exceder 1000 caracteres")
    private String technicianNotes;

    @Column(name = "admin_notes", columnDefinition = "TEXT")
    @Size(max = 1000, message = "Notas del admin no pueden exceder 1000 caracteres")
    private String adminNotes;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    // Relaciones
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Review> reviews = new HashSet<>();

    // Constructores
    public ServiceOrder() {}

    public ServiceOrder(User client, Service service, User technician, String title, String address, String city) {
        this.client = client;
        this.service = service;
        this.technician = technician;
        this.title = title;
        this.address = address;
        this.city = city;
        this.estimatedPrice = service.getPrice();
        generateOrderNumber();
    }

    // Métodos de utilidad
    private void generateOrderNumber() {
        this.orderNumber = "ORD-" + System.currentTimeMillis();
    }

    public boolean isPending() {
        return status == OrderStatus.PENDING;
    }

    public boolean isAccepted() {
        return status == OrderStatus.ACCEPTED;
    }

    public boolean isInProgress() {
        return status == OrderStatus.IN_PROGRESS;
    }

    public boolean isCompleted() {
        return status == OrderStatus.COMPLETED;
    }

    public boolean isCancelled() {
        return status == OrderStatus.CANCELLED;
    }

    public boolean isRejected() {
        return status == OrderStatus.REJECTED;
    }

    public boolean isPaid() {
        return paymentStatus == PaymentStatus.PAID;
    }

    public boolean canBeCancelled() {
        return status == OrderStatus.PENDING || status == OrderStatus.ACCEPTED;
    }

    public boolean canBeCompleted() {
        return status == OrderStatus.IN_PROGRESS;
    }

    public String getFullAddress() {
        StringBuilder fullAddress = new StringBuilder(address);
        if (city != null) {
            fullAddress.append(", ").append(city);
        }
        if (state != null) {
            fullAddress.append(", ").append(state);
        }
        if (zipCode != null) {
            fullAddress.append(" ").append(zipCode);
        }
        return fullAddress.toString();
    }

    public String getClientName() {
        return client != null ? client.getFullName() : "N/A";
    }

    public String getTechnicianName() {
        return technician != null ? technician.getFullName() : "N/A";
    }

    public String getServiceTitle() {
        return service != null ? service.getTitle() : "N/A";
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getClient() {
        return client;
    }

    public void setClient(User client) {
        this.client = client;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public User getTechnician() {
        return technician;
    }

    public void setTechnician(User technician) {
        this.technician = technician;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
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

    public LocalDateTime getScheduledDate() {
        return scheduledDate;
    }

    public void setScheduledDate(LocalDateTime scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public BigDecimal getEstimatedPrice() {
        return estimatedPrice;
    }

    public void setEstimatedPrice(BigDecimal estimatedPrice) {
        this.estimatedPrice = estimatedPrice;
    }

    public BigDecimal getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(BigDecimal finalPrice) {
        this.finalPrice = finalPrice;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
        if (status == OrderStatus.COMPLETED && completedAt == null) {
            this.completedAt = LocalDateTime.now();
        }
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getClientNotes() {
        return clientNotes;
    }

    public void setClientNotes(String clientNotes) {
        this.clientNotes = clientNotes;
    }

    public String getTechnicianNotes() {
        return technicianNotes;
    }

    public void setTechnicianNotes(String technicianNotes) {
        this.technicianNotes = technicianNotes;
    }

    public String getAdminNotes() {
        return adminNotes;
    }

    public void setAdminNotes(String adminNotes) {
        this.adminNotes = adminNotes;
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

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public Set<Review> getReviews() {
        return reviews;
    }

    public void setReviews(Set<Review> reviews) {
        this.reviews = reviews;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ServiceOrder that = (ServiceOrder) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "ServiceOrder{" +
                "id=" + id +
                ", orderNumber='" + orderNumber + '\'' +
                ", title='" + title + '\'' +
                ", status=" + status +
                ", paymentStatus=" + paymentStatus +
                '}';
    }
}