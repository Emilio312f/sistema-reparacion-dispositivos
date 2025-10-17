-- =================================================================
-- MARKETPLACE DE SERVICIOS TÉCNICOS - CREACIÓN DE BASE DE DATOS
-- =================================================================

-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS marketplace_servicios 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_spanish_ci;

USE marketplace_servicios;

-- =================================================================
-- TABLA: users (Usuarios del sistema)
-- =================================================================
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    phone VARCHAR(20),
    role ENUM('CLIENT', 'TECHNICIAN', 'ADMIN') NOT NULL DEFAULT 'CLIENT',
    is_active BOOLEAN DEFAULT TRUE,
    email_verified BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_email (email),
    INDEX idx_role (role),
    INDEX idx_active (is_active)
);

-- =================================================================
-- TABLA: technician_profiles (Perfiles de técnicos)
-- =================================================================
CREATE TABLE technician_profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    business_name VARCHAR(100),
    description TEXT,
    experience_years INT DEFAULT 0,
    hourly_rate DECIMAL(10,2),
    address VARCHAR(255),
    city VARCHAR(50),
    state VARCHAR(50),
    zip_code VARCHAR(10),
    latitude DECIMAL(10,8),
    longitude DECIMAL(11,8),
    is_available BOOLEAN DEFAULT TRUE,
    profile_image_url VARCHAR(255),
    rating DECIMAL(3,2) DEFAULT 0.00,
    total_reviews INT DEFAULT 0,
    total_jobs_completed INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_city (city),
    INDEX idx_available (is_available),
    INDEX idx_rating (rating)
);

-- =================================================================
-- TABLA: specialties (Especialidades de técnicos)
-- =================================================================
CREATE TABLE specialties (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    icon_url VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =================================================================
-- TABLA: technician_specialties (Relación many-to-many)
-- =================================================================
CREATE TABLE technician_specialties (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    technician_profile_id BIGINT NOT NULL,
    specialty_id BIGINT NOT NULL,
    is_primary BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (technician_profile_id) REFERENCES technician_profiles(id) ON DELETE CASCADE,
    FOREIGN KEY (specialty_id) REFERENCES specialties(id) ON DELETE CASCADE,
    UNIQUE KEY unique_tech_specialty (technician_profile_id, specialty_id),
    INDEX idx_technician (technician_profile_id),
    INDEX idx_specialty (specialty_id)
);

-- =================================================================
-- TABLA: services (Servicios ofrecidos por técnicos)
-- =================================================================
CREATE TABLE services (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    technician_profile_id BIGINT NOT NULL,
    specialty_id BIGINT NOT NULL,
    title VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    estimated_duration_hours INT,
    service_type ENUM('FIXED_PRICE', 'HOURLY_RATE', 'QUOTE_REQUIRED') DEFAULT 'FIXED_PRICE',
    is_active BOOLEAN DEFAULT TRUE,
    images_urls JSON,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (technician_profile_id) REFERENCES technician_profiles(id) ON DELETE CASCADE,
    FOREIGN KEY (specialty_id) REFERENCES specialties(id),
    INDEX idx_technician (technician_profile_id),
    INDEX idx_specialty (specialty_id),
    INDEX idx_price (price),
    INDEX idx_active (is_active)
);

-- =================================================================
-- TABLA: service_orders (Órdenes de servicio)
-- =================================================================
CREATE TABLE service_orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    client_id BIGINT NOT NULL,
    service_id BIGINT NOT NULL,
    technician_id BIGINT NOT NULL,
    order_number VARCHAR(50) NOT NULL UNIQUE,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    address VARCHAR(255) NOT NULL,
    city VARCHAR(50) NOT NULL,
    state VARCHAR(50),
    zip_code VARCHAR(10),
    scheduled_date DATETIME,
    estimated_price DECIMAL(10,2),
    final_price DECIMAL(10,2),
    status ENUM('PENDING', 'ACCEPTED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED', 'REJECTED') DEFAULT 'PENDING',
    payment_status ENUM('PENDING', 'PAID', 'REFUNDED') DEFAULT 'PENDING',
    client_notes TEXT,
    technician_notes TEXT,
    admin_notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    completed_at TIMESTAMP NULL,
    
    FOREIGN KEY (client_id) REFERENCES users(id),
    FOREIGN KEY (service_id) REFERENCES services(id),
    FOREIGN KEY (technician_id) REFERENCES users(id),
    INDEX idx_client (client_id),
    INDEX idx_technician (technician_id),
    INDEX idx_service (service_id),
    INDEX idx_status (status),
    INDEX idx_order_number (order_number),
    INDEX idx_scheduled_date (scheduled_date)
);

-- =================================================================
-- TABLA: reviews (Reseñas y calificaciones)
-- =================================================================
CREATE TABLE reviews (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    reviewer_id BIGINT NOT NULL,
    reviewed_id BIGINT NOT NULL,
    reviewer_type ENUM('CLIENT', 'TECHNICIAN') NOT NULL,
    rating INT NOT NULL CHECK (rating >= 1 AND rating <= 5),
    title VARCHAR(100),
    comment TEXT,
    is_public BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (order_id) REFERENCES service_orders(id) ON DELETE CASCADE,
    FOREIGN KEY (reviewer_id) REFERENCES users(id),
    FOREIGN KEY (reviewed_id) REFERENCES users(id),
    INDEX idx_order (order_id),
    INDEX idx_reviewer (reviewer_id),
    INDEX idx_reviewed (reviewed_id),
    INDEX idx_rating (rating),
    INDEX idx_public (is_public)
);

-- =================================================================
-- TABLA: notifications (Notificaciones del sistema)
-- =================================================================
CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(100) NOT NULL,
    message TEXT NOT NULL,
    type ENUM('ORDER_UPDATE', 'NEW_ORDER', 'REVIEW_RECEIVED', 'SYSTEM', 'PAYMENT') NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    data JSON,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user (user_id),
    INDEX idx_read (is_read),
    INDEX idx_type (type),
    INDEX idx_created (created_at)
);

-- =================================================================
-- TABLA: system_settings (Configuraciones del sistema)
-- =================================================================
CREATE TABLE system_settings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    setting_key VARCHAR(50) NOT NULL UNIQUE,
    setting_value TEXT,
    description TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- =================================================================
-- TRIGGERS PARA ACTUALIZAR RATING DE TÉCNICOS
-- =================================================================
DELIMITER //

CREATE TRIGGER update_technician_rating_after_review
AFTER INSERT ON reviews
FOR EACH ROW
BEGIN
    IF NEW.reviewer_type = 'CLIENT' THEN
        UPDATE technician_profiles tp
        JOIN users u ON tp.user_id = u.id
        SET 
            tp.rating = (
                SELECT AVG(r.rating) 
                FROM reviews r 
                WHERE r.reviewed_id = NEW.reviewed_id 
                AND r.reviewer_type = 'CLIENT'
            ),
            tp.total_reviews = (
                SELECT COUNT(*) 
                FROM reviews r 
                WHERE r.reviewed_id = NEW.reviewed_id 
                AND r.reviewer_type = 'CLIENT'
            )
        WHERE u.id = NEW.reviewed_id;
    END IF;
END //

CREATE TRIGGER update_technician_rating_after_review_update
AFTER UPDATE ON reviews
FOR EACH ROW
BEGIN
    IF NEW.reviewer_type = 'CLIENT' THEN
        UPDATE technician_profiles tp
        JOIN users u ON tp.user_id = u.id
        SET 
            tp.rating = (
                SELECT AVG(r.rating) 
                FROM reviews r 
                WHERE r.reviewed_id = NEW.reviewed_id 
                AND r.reviewer_type = 'CLIENT'
            ),
            tp.total_reviews = (
                SELECT COUNT(*) 
                FROM reviews r 
                WHERE r.reviewed_id = NEW.reviewed_id 
                AND r.reviewer_type = 'CLIENT'
            )
        WHERE u.id = NEW.reviewed_id;
    END IF;
END //

CREATE TRIGGER update_jobs_completed_after_order
AFTER UPDATE ON service_orders
FOR EACH ROW
BEGIN
    IF NEW.status = 'COMPLETED' AND OLD.status != 'COMPLETED' THEN
        UPDATE technician_profiles tp
        JOIN users u ON tp.user_id = u.id
        SET tp.total_jobs_completed = tp.total_jobs_completed + 1
        WHERE u.id = NEW.technician_id;
    END IF;
END //

DELIMITER ;

-- =================================================================
-- VISTAS ÚTILES
-- =================================================================

-- Vista de técnicos con información completa
CREATE VIEW v_technicians_complete AS
SELECT 
    u.id as user_id,
    u.email,
    u.first_name,
    u.last_name,
    u.phone,
    u.is_active,
    tp.id as profile_id,
    tp.business_name,
    tp.description,
    tp.experience_years,
    tp.hourly_rate,
    tp.address,
    tp.city,
    tp.state,
    tp.zip_code,
    tp.latitude,
    tp.longitude,
    tp.is_available,
    tp.profile_image_url,
    tp.rating,
    tp.total_reviews,
    tp.total_jobs_completed,
    GROUP_CONCAT(s.name SEPARATOR ', ') as specialties
FROM users u
JOIN technician_profiles tp ON u.id = tp.user_id
LEFT JOIN technician_specialties ts ON tp.id = ts.technician_profile_id
LEFT JOIN specialties s ON ts.specialty_id = s.id
WHERE u.role = 'TECHNICIAN' AND u.is_active = TRUE
GROUP BY u.id, tp.id;

-- Vista de órdenes con información completa
CREATE VIEW v_orders_complete AS
SELECT 
    so.id,
    so.order_number,
    so.title,
    so.description,
    so.address,
    so.city,
    so.state,
    so.scheduled_date,
    so.estimated_price,
    so.final_price,
    so.status,
    so.payment_status,
    so.created_at,
    so.completed_at,
    -- Cliente
    uc.id as client_id,
    uc.first_name as client_first_name,
    uc.last_name as client_last_name,
    uc.email as client_email,
    uc.phone as client_phone,
    -- Técnico
    ut.id as technician_id,
    ut.first_name as technician_first_name,
    ut.last_name as technician_last_name,
    ut.email as technician_email,
    ut.phone as technician_phone,
    tp.business_name as technician_business_name,
    tp.rating as technician_rating,
    -- Servicio
    s.title as service_title,
    s.price as service_price,
    sp.name as specialty_name
FROM service_orders so
JOIN users uc ON so.client_id = uc.id
JOIN users ut ON so.technician_id = ut.id
JOIN technician_profiles tp ON ut.id = tp.user_id
JOIN services s ON so.service_id = s.id
JOIN specialties sp ON s.specialty_id = sp.id;

COMMIT;