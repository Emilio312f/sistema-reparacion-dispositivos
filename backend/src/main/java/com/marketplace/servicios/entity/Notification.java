package com.marketplace.servicios.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Entidad Notification - Representa las notificaciones del sistema
 * 
 * Gestiona las notificaciones enviadas a los usuarios sobre
 * actualizaciones de órdenes, nuevas reseñas, pagos, etc.
 */
@Entity
@Table(name = "notifications")
@EntityListeners(AuditingEntityListener.class)
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    @NotBlank(message = "Título de notificación es obligatorio")
    @Size(max = 100, message = "Título no puede exceder 100 caracteres")
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    @NotBlank(message = "Mensaje de notificación es obligatorio")
    @Size(max = 500, message = "Mensaje no puede exceder 500 caracteres")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType type;

    @Column(name = "is_read")
    private Boolean isRead = false;

    @Column(columnDefinition = "JSON")
    private String data; // JSON string con datos adicionales

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Constructores
    public Notification() {}

    public Notification(User user, String title, String message, NotificationType type) {
        this.user = user;
        this.title = title;
        this.message = message;
        this.type = type;
    }

    public Notification(User user, String title, String message, NotificationType type, String data) {
        this.user = user;
        this.title = title;
        this.message = message;
        this.type = type;
        this.data = data;
    }

    // Métodos de utilidad
    public void markAsRead() {
        this.isRead = true;
    }

    public void markAsUnread() {
        this.isRead = false;
    }

    public boolean isOrderUpdate() {
        return type == NotificationType.ORDER_UPDATE;
    }

    public boolean isNewOrder() {
        return type == NotificationType.NEW_ORDER;
    }

    public boolean isReviewReceived() {
        return type == NotificationType.REVIEW_RECEIVED;
    }

    public boolean isPaymentNotification() {
        return type == NotificationType.PAYMENT;
    }

    public boolean isSystemNotification() {
        return type == NotificationType.SYSTEM;
    }

    public String getUserName() {
        return user != null ? user.getFullName() : "N/A";
    }

    public String getTypeDisplayName() {
        return type != null ? type.getDisplayName() : "N/A";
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public NotificationType getType() {
        return type;
    }

    public void setType(NotificationType type) {
        this.type = type;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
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
        Notification that = (Notification) obj;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", type=" + type +
                ", isRead=" + isRead +
                ", createdAt=" + createdAt +
                '}';
    }
}