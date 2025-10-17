# Marketplace de Servicios Técnicos

Sistema web completo para conectar clientes con técnicos especializados (electricistas, mecánicos, soldadores, etc.).

## 📋 Descripción del Proyecto

Plataforma que permite:

### 👥 Clientes
- Buscar técnicos por especialidad
- Ver perfiles y calificaciones
- Contratar servicios
- Dejar reseñas

### 🔧 Técnicos
- Crear perfil profesional
- Gestionar especialidades y precios
- Administrar disponibilidad
- Aceptar/rechazar solicitudes

### 🛡️ Administradores
- Ver estadísticas del sistema
- Gestionar usuarios (activar/bloquear)
- Supervisar solicitudes y reseñas

## 🏗️ Arquitectura del Sistema

```
marketplace-servicios-tecnicos/
├── backend/           # Spring Boot + MySQL
├── frontend/          # Angular
├── database/          # Scripts SQL
└── docs/             # Documentación
```

## 🚀 Tecnologías Utilizadas

### Backend
- **Spring Boot 3.x** - Framework principal
- **Spring Security** - Autenticación y autorización
- **JWT** - Tokens de autenticación
- **Spring Data JPA** - ORM
- **MySQL/PostgreSQL** - Base de datos
- **Maven** - Gestión de dependencias

### Frontend
- **Angular 17+** - Framework frontend
- **TypeScript** - Lenguaje principal
- **Angular Router** - Navegación con guards
- **Reactive Forms** - Formularios con validaciones
- **HttpClient** - Consumo de APIs
- **Bootstrap/Angular Material** - UI Components

### Base de Datos
- **MySQL** - Base de datos principal
- **Flyway** - Migraciones de BD

## 📁 Estructura del Proyecto

### Backend (Spring Boot)
```
backend/
├── src/main/java/com/marketplace/
│   ├── config/          # Configuraciones (Security, CORS)
│   ├── controller/      # Controladores REST
│   ├── dto/            # Data Transfer Objects
│   ├── entity/         # Entidades JPA
│   ├── repository/     # Repositorios de datos
│   ├── service/        # Lógica de negocio
│   ├── security/       # JWT y autenticación
│   └── exception/      # Manejo de errores
└── src/main/resources/
    ├── application.yml
    └── db/migration/   # Scripts Flyway
```

### Frontend (Angular)
```
frontend/
├── src/app/
│   ├── core/           # Servicios principales
│   ├── shared/         # Componentes compartidos
│   ├── features/       # Módulos por funcionalidad
│   │   ├── auth/       # Login/Register
│   │   ├── client/     # Panel de clientes
│   │   ├── technician/ # Panel de técnicos
│   │   └── admin/      # Panel de administrador
│   ├── guards/         # Guards de protección
│   └── interceptors/   # HTTP Interceptors
```

## 🔐 Roles del Sistema

- **CLIENT** - Cliente que busca servicios
- **TECHNICIAN** - Técnico que ofrece servicios
- **ADMIN** - Administrador del sistema

## 📊 Base de Datos

### Tablas Principales
- `users` - Usuarios del sistema
- `technician_profiles` - Perfiles de técnicos
- `services` - Servicios ofrecidos
- `service_orders` - Órdenes de servicio
- `reviews` - Reseñas y calificaciones

## 🚀 Cómo Ejecutar el Proyecto

### Prerrequisitos
- Java 17+
- Node.js 18+
- MySQL 8.0+
- Maven 3.6+
- Angular CLI

### Backend
```bash
cd backend
mvn spring-boot:run
```

### Frontend
```bash
cd frontend
npm install
ng serve
```

### Base de Datos
```bash
# Crear base de datos
mysql -u root -p < database/init.sql
```

## 📝 API Endpoints

### Autenticación
- `POST /api/auth/register` - Registro de usuarios
- `POST /api/auth/login` - Inicio de sesión

### Usuarios
- `GET /api/users/profile` - Perfil del usuario
- `PUT /api/users/profile` - Actualizar perfil

### Servicios
- `GET /api/services` - Listar servicios
- `POST /api/services` - Crear servicio (TECHNICIAN)

### Órdenes
- `GET /api/orders` - Listar órdenes
- `POST /api/orders` - Crear orden (CLIENT)

### Administración
- `GET /api/admin/stats` - Estadísticas (ADMIN)
- `GET /api/admin/users` - Gestionar usuarios (ADMIN)

## 🔒 Seguridad

- Autenticación basada en JWT
- Protección de rutas por roles
- Validación de datos en backend y frontend
- Manejo seguro de contraseñas (BCrypt)

## 📈 Características Principales

1. **Sistema de Roles** - Cliente, Técnico, Administrador
2. **Búsqueda Avanzada** - Por especialidad, ubicación, precio
3. **Sistema de Reseñas** - Calificaciones y comentarios
4. **Dashboard Administrativo** - Estadísticas y gestión
5. **Responsive Design** - Compatible con móviles

## 🤝 Contribución

1. Fork el proyecto
2. Crea una rama feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -m 'Agregar nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para más detalles.