-- =================================================================
-- MARKETPLACE DE SERVICIOS TÉCNICOS - DATOS DE EJEMPLO
-- =================================================================

USE marketplace_servicios;

-- =================================================================
-- INSERTAR ESPECIALIDADES
-- =================================================================
INSERT INTO specialties (name, description, icon_url, is_active) VALUES
('Electricista', 'Instalación y reparación de sistemas eléctricos', 'icons/electrician.svg', TRUE),
('Plomero', 'Reparación e instalación de tuberías y sistemas de agua', 'icons/plumber.svg', TRUE),
('Mecánico Automotriz', 'Reparación y mantenimiento de vehículos', 'icons/mechanic.svg', TRUE),
('Soldador', 'Trabajos de soldadura en metal y estructuras', 'icons/welder.svg', TRUE),
('Carpintero', 'Trabajos en madera y estructuras de madera', 'icons/carpenter.svg', TRUE),
('Técnico en Aires Acondicionados', 'Instalación y reparación de sistemas de climatización', 'icons/hvac.svg', TRUE),
('Técnico en Electrodomésticos', 'Reparación de electrodomésticos del hogar', 'icons/appliance.svg', TRUE),
('Jardinero', 'Mantenimiento y diseño de jardines', 'icons/gardener.svg', TRUE),
('Pintor', 'Pintura de interiores y exteriores', 'icons/painter.svg', TRUE),
('Técnico en Computadoras', 'Reparación y mantenimiento de equipos de cómputo', 'icons/computer.svg', TRUE);

-- =================================================================
-- INSERTAR USUARIOS DE EJEMPLO
-- =================================================================

-- Administrador
INSERT INTO users (email, password, first_name, last_name, phone, role, is_active, email_verified) VALUES
('admin@marketplace.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'Admin', 'Sistema', '+1234567890', 'ADMIN', TRUE, TRUE);

-- Clientes
INSERT INTO users (email, password, first_name, last_name, phone, role, is_active, email_verified) VALUES
('juan.perez@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'Juan', 'Pérez', '+52555123456', 'CLIENT', TRUE, TRUE),
('maria.garcia@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'María', 'García', '+52555234567', 'CLIENT', TRUE, TRUE),
('carlos.lopez@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'Carlos', 'López', '+52555345678', 'CLIENT', TRUE, TRUE),
('ana.martinez@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'Ana', 'Martínez', '+52555456789', 'CLIENT', TRUE, TRUE);

-- Técnicos
INSERT INTO users (email, password, first_name, last_name, phone, role, is_active, email_verified) VALUES
('electricista.rodriguez@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'Roberto', 'Rodríguez', '+52555567890', 'TECHNICIAN', TRUE, TRUE),
('plomero.sanchez@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'Pedro', 'Sánchez', '+52555678901', 'TECHNICIAN', TRUE, TRUE),
('mecanico.torres@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'Miguel', 'Torres', '+52555789012', 'TECHNICIAN', TRUE, TRUE),
('soldador.herrera@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'José', 'Herrera', '+52555890123', 'TECHNICIAN', TRUE, TRUE),
('carpintero.morales@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'Luis', 'Morales', '+52555901234', 'TECHNICIAN', TRUE, TRUE),
('hvac.jimenez@email.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z2EHA4OQPZN8DONoun8PZSKT', 'Fernando', 'Jiménez', '+52555012345', 'TECHNICIAN', TRUE, TRUE);

-- =================================================================
-- INSERTAR PERFILES DE TÉCNICOS
-- =================================================================
INSERT INTO technician_profiles (user_id, business_name, description, experience_years, hourly_rate, address, city, state, zip_code, latitude, longitude, is_available, profile_image_url, rating, total_reviews, total_jobs_completed) VALUES
-- Roberto Rodríguez (Electricista)
(5, 'ElectroServ Pro', 'Electricista certificado con más de 8 años de experiencia. Especializado en instalaciones residenciales y comerciales, sistemas de iluminación, y reparaciones eléctricas de emergencia.', 8, 450.00, 'Av. Insurgentes Sur 1234', 'Ciudad de México', 'CDMX', '03100', 19.3910, -99.1640, TRUE, 'profiles/electricista_rodriguez.jpg', 4.8, 45, 120),

-- Pedro Sánchez (Plomero)
(6, 'AquaFix Solutions', 'Plomero profesional con experiencia en reparaciones de emergencia, instalación de tuberías, y sistemas de calefacción. Disponible 24/7 para emergencias.', 6, 380.00, 'Calle Revolución 567', 'Guadalajara', 'Jalisco', '44100', 20.6597, -103.3496, TRUE, 'profiles/plomero_sanchez.jpg', 4.6, 38, 95),

-- Miguel Torres (Mecánico)
(7, 'AutoRepair Torres', 'Mecánico automotriz especializado en autos europeos y americanos. Diagnóstico computarizado, reparación de motores, transmisiones y sistemas eléctricos automotrices.', 10, 500.00, 'Blvd. López Mateos 890', 'Monterrey', 'Nuevo León', '64000', 25.6866, -100.3161, TRUE, 'profiles/mecanico_torres.jpg', 4.9, 62, 180),

-- José Herrera (Soldador)
(8, 'SoldaTec Industrial', 'Soldador certificado en procesos MIG, TIG y por arco. Especializado en estructuras metálicas, reparaciones industriales y trabajos de herrería artística.', 12, 520.00, 'Zona Industrial Norte 123', 'Tijuana', 'Baja California', '22000', 32.5027, -117.0039, TRUE, 'profiles/soldador_herrera.jpg', 4.7, 28, 85),

-- Luis Morales (Carpintero)
(9, 'MaderaCraft', 'Carpintero especializado en muebles a medida, remodelaciones, y trabajos de ebanistería. Más de 7 años creando espacios únicos con materiales de primera calidad.', 7, 420.00, 'Av. Universidad 456', 'Puebla', 'Puebla', '72000', 19.0414, -98.2063, TRUE, 'profiles/carpintero_morales.jpg', 4.5, 35, 78),

-- Fernando Jiménez (HVAC)
(10, 'ClimaConfort Tech', 'Técnico especializado en aire acondicionado y climatización. Instalación, mantenimiento y reparación de sistemas residenciales y comerciales. Certificado EPA.', 9, 480.00, 'Av. Tecnológico 789', 'Mérida', 'Yucatán', '97000', 20.9674, -89.5926, TRUE, 'profiles/hvac_jimenez.jpg', 4.8, 41, 110);

-- =================================================================
-- INSERTAR ESPECIALIDADES DE TÉCNICOS
-- =================================================================
INSERT INTO technician_specialties (technician_profile_id, specialty_id, is_primary) VALUES
-- Roberto Rodríguez (Electricista)
(1, 1, TRUE),

-- Pedro Sánchez (Plomero)
(2, 2, TRUE),

-- Miguel Torres (Mecánico)
(3, 3, TRUE),

-- José Herrera (Soldador)
(4, 4, TRUE),

-- Luis Morales (Carpintero)
(5, 5, TRUE),

-- Fernando Jiménez (HVAC)
(6, 6, TRUE);

-- Especialidades secundarias
INSERT INTO technician_specialties (technician_profile_id, specialty_id, is_primary) VALUES
-- Roberto también hace trabajos de electrodomésticos
(1, 7, FALSE),
-- Pedro también hace trabajos de jardinería (riego)
(2, 8, FALSE),
-- Luis también hace trabajos de pintura
(5, 9, FALSE);

-- =================================================================
-- INSERTAR SERVICIOS
-- =================================================================
INSERT INTO services (technician_profile_id, specialty_id, title, description, price, estimated_duration_hours, service_type, is_active, images_urls) VALUES
-- Servicios de Roberto (Electricista)
(1, 1, 'Instalación de Contactos y Interruptores', 'Instalación profesional de contactos, interruptores y placas. Incluye materiales básicos y mano de obra.', 1200.00, 2, 'FIXED_PRICE', TRUE, '["services/electrical_outlets.jpg", "services/switches.jpg"]'),
(1, 1, 'Reparación de Fallas Eléctricas', 'Diagnóstico y reparación de problemas eléctricos en el hogar. Incluye revisión de breakers y cableado.', 800.00, 3, 'HOURLY_RATE', TRUE, '["services/electrical_repair.jpg"]'),
(1, 1, 'Instalación de Ventilador de Techo', 'Instalación completa de ventilador de techo incluyendo cableado y conexiones eléctricas.', 1500.00, 2, 'FIXED_PRICE', TRUE, '["services/ceiling_fan.jpg"]'),

-- Servicios de Pedro (Plomero)
(2, 2, 'Reparación de Fugas de Agua', 'Localización y reparación de fugas en tuberías, llaves y conexiones. Servicio de emergencia disponible.', 600.00, 1, 'HOURLY_RATE', TRUE, '["services/water_leak.jpg"]'),
(2, 2, 'Instalación de Regadera', 'Instalación completa de regadera incluyendo mezcladora y conexiones hidráulicas.', 2000.00, 3, 'FIXED_PRICE', TRUE, '["services/shower_install.jpg"]'),
(2, 2, 'Destapado de Drenajes', 'Servicio profesional de destapado de drenajes y coladeras con equipo especializado.', 800.00, 1, 'FIXED_PRICE', TRUE, '["services/drain_cleaning.jpg"]'),

-- Servicios de Miguel (Mecánico)
(3, 3, 'Diagnóstico Computarizado', 'Diagnóstico completo del vehículo con escáner automotriz. Incluye reporte detallado de fallas.', 800.00, 1, 'FIXED_PRICE', TRUE, '["services/car_diagnostic.jpg"]'),
(3, 3, 'Cambio de Aceite y Filtros', 'Servicio completo de cambio de aceite, filtro de aceite y revisión general de niveles.', 1200.00, 1, 'FIXED_PRICE', TRUE, '["services/oil_change.jpg"]'),
(3, 3, 'Reparación de Frenos', 'Reparación y mantenimiento del sistema de frenos. Incluye pastillas, discos y líquido de frenos.', 2500.00, 4, 'QUOTE_REQUIRED', TRUE, '["services/brake_repair.jpg"]'),

-- Servicios de José (Soldador)
(4, 4, 'Soldadura de Estructuras Metálicas', 'Soldadura profesional de estructuras, rejas, portones y trabajos industriales.', 800.00, 2, 'HOURLY_RATE', TRUE, '["services/metal_welding.jpg"]'),
(4, 4, 'Reparación de Puertas Metálicas', 'Reparación y refuerzo de puertas metálicas, portones y estructuras dañadas.', 1500.00, 3, 'FIXED_PRICE', TRUE, '["services/metal_door_repair.jpg"]'),

-- Servicios de Luis (Carpintero)
(5, 5, 'Fabricación de Muebles a Medida', 'Diseño y fabricación de muebles personalizados en madera. Incluye planos y materiales.', 5000.00, 40, 'QUOTE_REQUIRED', TRUE, '["services/custom_furniture.jpg"]'),
(5, 5, 'Reparación de Puertas de Madera', 'Reparación, ajuste y restauración de puertas de madera. Incluye herrajes si es necesario.', 1200.00, 2, 'FIXED_PRICE', TRUE, '["services/wood_door_repair.jpg"]'),
(5, 5, 'Instalación de Pisos de Madera', 'Instalación profesional de pisos de madera, parquet o laminado. Incluye preparación de superficie.', 300.00, 8, 'HOURLY_RATE', TRUE, '["services/wood_flooring.jpg"]'),

-- Servicios de Fernando (HVAC)
(6, 6, 'Mantenimiento de Aire Acondicionado', 'Servicio completo de mantenimiento: limpieza, revisión de gas refrigerante y filtros.', 1500.00, 2, 'FIXED_PRICE', TRUE, '["services/ac_maintenance.jpg"]'),
(6, 6, 'Instalación de Minisplit', 'Instalación completa de equipo minisplit incluyendo tubería, cableado y puesta en marcha.', 3500.00, 6, 'FIXED_PRICE', TRUE, '["services/minisplit_install.jpg"]'),
(6, 6, 'Reparación de Aires Acondicionados', 'Diagnóstico y reparación de fallas en equipos de aire acondicionado residenciales y comerciales.', 600.00, 2, 'HOURLY_RATE', TRUE, '["services/ac_repair.jpg"]');

-- =================================================================
-- INSERTAR ÓRDENES DE EJEMPLO
-- =================================================================
INSERT INTO service_orders (client_id, service_id, technician_id, order_number, title, description, address, city, state, zip_code, scheduled_date, estimated_price, final_price, status, payment_status, client_notes, technician_notes) VALUES
-- Orden completada
(2, 1, 5, 'ORD-2024-001', 'Instalación de Contactos en Cocina', 'Necesito instalar 4 contactos nuevos en la cocina para electrodomésticos', 'Calle Morelos 123, Col. Centro', 'Ciudad de México', 'CDMX', '06000', '2024-01-15 10:00:00', 1200.00, 1200.00, 'COMPLETED', 'PAID', 'Por favor llegue puntual, estará la señora María en casa', 'Trabajo completado satisfactoriamente. Contactos instalados con certificación.'),

-- Orden en progreso
(3, 4, 6, 'ORD-2024-002', 'Reparación de Fuga en Baño', 'Hay una fuga en la tubería del lavabo del baño principal', 'Av. Juárez 456, Col. Roma Norte', 'Ciudad de México', 'CDMX', '06700', '2024-01-20 14:00:00', 600.00, NULL, 'IN_PROGRESS', 'PENDING', 'La fuga es debajo del lavabo, favor de traer herramientas necesarias', 'Iniciando trabajo. Fuga localizada en conexión de mezcladora.'),

-- Orden pendiente
(4, 7, 7, 'ORD-2024-003', 'Diagnóstico de Auto', 'Mi auto hace ruidos extraños al acelerar, necesito un diagnóstico', 'Calle Insurgentes 789, Col. Del Valle', 'Ciudad de México', 'CDMX', '03100', '2024-01-25 09:00:00', 800.00, NULL, 'ACCEPTED', 'PENDING', 'Auto Honda Civic 2018, color azul', NULL);

-- =================================================================
-- INSERTAR RESEÑAS DE EJEMPLO
-- =================================================================
INSERT INTO reviews (order_id, reviewer_id, reviewed_id, reviewer_type, rating, title, comment, is_public) VALUES
-- Reseña de cliente para electricista Roberto
(1, 2, 5, 'CLIENT', 5, 'Excelente Trabajo', 'Roberto hizo un trabajo impecable. Muy profesional, puntual y limpio. Los contactos quedaron perfectos y explicó todo el proceso. Definitivamente lo recomiendo y lo volveré a contratar.', TRUE),

-- Reseña de técnico para cliente
(1, 5, 2, 'TECHNICIAN', 5, 'Cliente Excelente', 'Juan fue muy claro con sus necesidades y muy respetuoso. El lugar de trabajo estaba preparado y facilitó mucho la instalación. Excelente comunicación.', TRUE);

-- =================================================================
-- INSERTAR NOTIFICACIONES DE EJEMPLO
-- =================================================================
INSERT INTO notifications (user_id, title, message, type, is_read, data) VALUES
-- Notificaciones para cliente Juan
(2, 'Orden Completada', 'Tu orden ORD-2024-001 ha sido completada exitosamente. Puedes dejar una reseña al técnico.', 'ORDER_UPDATE', TRUE, '{"order_id": 1, "status": "COMPLETED"}'),
(2, 'Nueva Reseña Recibida', 'Has recibido una nueva reseña de 5 estrellas del técnico Roberto Rodríguez.', 'REVIEW_RECEIVED', FALSE, '{"review_id": 2, "rating": 5}'),

-- Notificaciones para técnico Roberto
(5, 'Nueva Orden Asignada', 'Tienes una nueva solicitud de servicio para instalación de contactos.', 'NEW_ORDER', TRUE, '{"order_id": 1, "client_name": "Juan Pérez"}'),
(5, 'Pago Recibido', 'Has recibido el pago de $1,200.00 por la orden ORD-2024-001.', 'PAYMENT', FALSE, '{"order_id": 1, "amount": 1200.00}');

-- =================================================================
-- INSERTAR CONFIGURACIONES DEL SISTEMA
-- =================================================================
INSERT INTO system_settings (setting_key, setting_value, description, is_active) VALUES
('commission_percentage', '10', 'Porcentaje de comisión que cobra la plataforma', TRUE),
('min_service_price', '200', 'Precio mínimo para un servicio en pesos mexicanos', TRUE),
('max_service_price', '50000', 'Precio máximo para un servicio en pesos mexicanos', TRUE),
('review_days_limit', '30', 'Días límite para dejar una reseña después de completar un servicio', TRUE),
('maintenance_mode', 'false', 'Modo de mantenimiento del sistema', TRUE),
('max_images_per_service', '5', 'Número máximo de imágenes por servicio', TRUE),
('notification_email_enabled', 'true', 'Habilitar notificaciones por email', TRUE),
('sms_notifications_enabled', 'false', 'Habilitar notificaciones por SMS', TRUE);

COMMIT;

-- =================================================================
-- CONSULTAS DE VERIFICACIÓN
-- =================================================================

-- Verificar datos insertados
SELECT 'Users' as tabla, COUNT(*) as total FROM users
UNION ALL
SELECT 'Technician Profiles' as tabla, COUNT(*) as total FROM technician_profiles
UNION ALL
SELECT 'Specialties' as tabla, COUNT(*) as total FROM specialties
UNION ALL
SELECT 'Services' as tabla, COUNT(*) as total FROM services
UNION ALL
SELECT 'Orders' as tabla, COUNT(*) as total FROM service_orders
UNION ALL
SELECT 'Reviews' as tabla, COUNT(*) as total FROM reviews
UNION ALL
SELECT 'Notifications' as tabla, COUNT(*) as total FROM notifications
UNION ALL
SELECT 'Settings' as tabla, COUNT(*) as total FROM system_settings;