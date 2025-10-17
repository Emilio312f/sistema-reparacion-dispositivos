# Base de Datos - Marketplace de Servicios Técnicos

## 📊 Esquema de Base de Datos

### Estructura Principal

```sql
📦 marketplace_servicios
├── 👥 users                    # Usuarios del sistema
├── 🔧 technician_profiles      # Perfiles de técnicos
├── 🎯 specialties              # Especialidades técnicas
├── 🔗 technician_specialties   # Relación técnico-especialidad
├── 🛠️  services                # Servicios ofrecidos
├── 📋 service_orders           # Órdenes de servicio
├── ⭐ reviews                  # Reseñas y calificaciones
├── 🔔 notifications           # Notificaciones del sistema
└── ⚙️  system_settings        # Configuraciones
```

## 🗂️ Descripción de Tablas

### 👥 **users**
Almacena todos los usuarios del sistema (clientes, técnicos, administradores).

**Campos principales:**
- `id` - Identificador único
- `email` - Email único del usuario
- `password` - Contraseña encriptada (BCrypt)
- `first_name`, `last_name` - Nombre completo
- `phone` - Teléfono de contacto
- `role` - Rol: CLIENT, TECHNICIAN, ADMIN
- `is_active` - Estado activo/inactivo
- `email_verified` - Verificación de email

### 🔧 **technician_profiles**
Información adicional específica para técnicos.

**Campos principales:**
- `user_id` - Referencia a la tabla users
- `business_name` - Nombre del negocio
- `description` - Descripción del técnico
- `experience_years` - Años de experiencia
- `hourly_rate` - Tarifa por hora
- `address`, `city`, `state` - Ubicación
- `latitude`, `longitude` - Coordenadas GPS
- `rating` - Calificación promedio (calculada automáticamente)
- `total_reviews` - Total de reseñas
- `total_jobs_completed` - Trabajos completados

### 🎯 **specialties**
Catálogo de especialidades técnicas disponibles.

**Especialidades incluidas:**
- Electricista
- Plomero
- Mecánico Automotriz
- Soldador
- Carpintero
- Técnico en Aires Acondicionados
- Técnico en Electrodomésticos
- Jardinero
- Pintor
- Técnico en Computadoras

### 🛠️ **services**
Servicios específicos ofrecidos por cada técnico.

**Campos principales:**
- `technician_profile_id` - Técnico que ofrece el servicio
- `specialty_id` - Especialidad del servicio
- `title` - Título del servicio
- `description` - Descripción detallada
- `price` - Precio del servicio
- `service_type` - Tipo: FIXED_PRICE, HOURLY_RATE, QUOTE_REQUIRED
- `images_urls` - URLs de imágenes (JSON)

### 📋 **service_orders**
Órdenes de servicio entre clientes y técnicos.

**Estados de orden:**
- `PENDING` - Esperando respuesta del técnico
- `ACCEPTED` - Aceptada por el técnico
- `IN_PROGRESS` - En proceso
- `COMPLETED` - Completada
- `CANCELLED` - Cancelada
- `REJECTED` - Rechazada

**Estados de pago:**
- `PENDING` - Pago pendiente
- `PAID` - Pagado
- `REFUNDED` - Reembolsado

### ⭐ **reviews**
Sistema de reseñas bidireccional (cliente ↔ técnico).

**Campos principales:**
- `order_id` - Orden relacionada
- `reviewer_id` - Quien hace la reseña
- `reviewed_id` - Quien recibe la reseña
- `reviewer_type` - CLIENT o TECHNICIAN
- `rating` - Calificación 1-5 estrellas
- `comment` - Comentario opcional

## 🔄 Triggers Automáticos

### Actualización de Rating
- **Trigger:** `update_technician_rating_after_review`
- **Función:** Actualiza automáticamente el rating promedio y total de reseñas cuando se crea o actualiza una reseña

### Contador de Trabajos
- **Trigger:** `update_jobs_completed_after_order`
- **Función:** Incrementa el contador de trabajos completados cuando una orden cambia a estado COMPLETED

## 👁️ Vistas Útiles

### `v_technicians_complete`
Vista completa de técnicos con todas sus especialidades.

```sql
SELECT * FROM v_technicians_complete 
WHERE city = 'Ciudad de México' 
AND rating >= 4.5 
AND is_available = TRUE;
```

### `v_orders_complete`
Vista completa de órdenes con información de cliente, técnico y servicio.

```sql
SELECT * FROM v_orders_complete 
WHERE status = 'PENDING' 
ORDER BY created_at DESC;
```

## 🚀 Instalación

### 1. Crear la Base de Datos
```bash
mysql -u root -p < init.sql
```

### 2. Cargar Datos de Ejemplo
```bash
mysql -u root -p < sample_data.sql
```

### 3. Verificar Instalación
```sql
USE marketplace_servicios;
SHOW TABLES;
```

## 🔐 Usuarios de Ejemplo

### Credenciales de Prueba
**Contraseña para todos:** `password123`

**Administrador:**
- Email: `admin@marketplace.com`
- Rol: ADMIN

**Clientes:**
- `juan.perez@email.com` - CLIENT
- `maria.garcia@email.com` - CLIENT
- `carlos.lopez@email.com` - CLIENT
- `ana.martinez@email.com` - CLIENT

**Técnicos:**
- `electricista.rodriguez@email.com` - TECHNICIAN (Electricista)
- `plomero.sanchez@email.com` - TECHNICIAN (Plomero)
- `mecanico.torres@email.com` - TECHNICIAN (Mecánico)
- `soldador.herrera@email.com` - TECHNICIAN (Soldador)
- `carpintero.morales@email.com` - TECHNICIAN (Carpintero)
- `hvac.jimenez@email.com` - TECHNICIAN (HVAC)

## 🔍 Consultas Útiles

### Técnicos por Ciudad
```sql
SELECT 
    u.first_name, 
    u.last_name, 
    tp.business_name, 
    tp.city, 
    tp.rating,
    GROUP_CONCAT(s.name) as specialties
FROM users u
JOIN technician_profiles tp ON u.id = tp.user_id
JOIN technician_specialties ts ON tp.id = ts.technician_profile_id
JOIN specialties s ON ts.specialty_id = s.id
WHERE tp.city = 'Ciudad de México'
GROUP BY u.id;
```

### Órdenes Pendientes
```sql
SELECT 
    so.order_number,
    so.title,
    so.scheduled_date,
    uc.first_name as client_name,
    ut.first_name as technician_name,
    s.name as specialty
FROM service_orders so
JOIN users uc ON so.client_id = uc.id
JOIN users ut ON so.technician_id = ut.id
JOIN services srv ON so.service_id = srv.id
JOIN specialties s ON srv.specialty_id = s.id
WHERE so.status = 'PENDING';
```

### Estadísticas Generales
```sql
SELECT 
    (SELECT COUNT(*) FROM users WHERE role = 'CLIENT') as total_clients,
    (SELECT COUNT(*) FROM users WHERE role = 'TECHNICIAN') as total_technicians,
    (SELECT COUNT(*) FROM service_orders) as total_orders,
    (SELECT COUNT(*) FROM service_orders WHERE status = 'COMPLETED') as completed_orders,
    (SELECT AVG(rating) FROM reviews WHERE reviewer_type = 'CLIENT') as avg_technician_rating;
```

## ⚙️ Configuración

### Variables del Sistema
Las configuraciones se almacenan en la tabla `system_settings`:

- `commission_percentage` - Comisión de la plataforma (10%)
- `min_service_price` - Precio mínimo de servicio ($200)
- `max_service_price` - Precio máximo de servicio ($50,000)
- `review_days_limit` - Días para dejar reseña (30)

## 🔧 Mantenimiento

### Backup Recomendado
```bash
# Backup completo
mysqldump -u root -p marketplace_servicios > backup_$(date +%Y%m%d).sql

# Backup solo estructura
mysqldump -u root -p --no-data marketplace_servicios > structure_$(date +%Y%m%d).sql
```

### Limpieza de Datos
```sql
-- Eliminar notificaciones antiguas (más de 30 días)
DELETE FROM notifications 
WHERE created_at < DATE_SUB(NOW(), INTERVAL 30 DAY) 
AND is_read = TRUE;

-- Eliminar órdenes canceladas antiguas (más de 6 meses)
DELETE FROM service_orders 
WHERE status = 'CANCELLED' 
AND created_at < DATE_SUB(NOW(), INTERVAL 6 MONTH);
```

## 📈 Optimización

### Índices Recomendados
La base de datos ya incluye índices optimizados para:
- Búsquedas por email
- Filtros por rol y estado
- Búsquedas geográficas
- Consultas de órdenes por estado
- Búsquedas por calificación

### Monitoreo
```sql
-- Consultas lentas
SHOW PROCESSLIST;

-- Uso de índices
EXPLAIN SELECT * FROM technician_profiles WHERE city = 'Ciudad de México';
```