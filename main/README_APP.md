# Sanos & Salvos - Sistema de Mascotas Perdidas y Encontradas 🐾

Una aplicación web completa para reportar, buscar y reunir mascotas perdidas y encontradas usando geolocalización segura.

## Características

- ✅ **Registro y Login de Usuarios**
- ✅ **CRUD Completo de Mascotas** (Crear, Leer, Actualizar, Eliminar)
- ✅ **CRUD de Usuarios**
- ✅ **Mapa Interactivo** con Leaflet.js
- ✅ **Sistema de Privacidad**: Muestra rango de 5km en vez de ubicación exacta
- ✅ **API REST** para integración
- ✅ **Autenticación con Spring Security**
- ✅ **Interfaz Responsiva** con Bootstrap 5
- ✅ **Docker y Docker Compose** listos para producción

## Requisitos Previos

- Java 17+
- Maven 3.9+
- Docker & Docker Compose (opcional, para containerización)

## Instalación Local

### 1. Clonar el Repositorio
```bash
git clone https://github.com/sanos-salvos/mascotas.git
cd mascotas/main
```

### 2. Construir con Maven
```bash
mvn clean install
```

### 3. Ejecutar la Aplicación
```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## Credenciales por Defecto
- Usuario: `admin`
- Contraseña: `admin123`

## Uso con Docker

### Construcción de Imagen
```bash
docker build -t sanos-salvos:latest .
```

### Ejecutar Contenedor Único
```bash
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:h2:mem:testdb \
  sanos-salvos:latest
```

### Ejecutar con Docker Compose
```bash
docker-compose up -d
```

Esto iniciará:
- **App Spring Boot**: http://localhost:8080
- **PostgreSQL**: localhost:5432 (usuario: `sanos_user`, contraseña: `sanos_password123`)

## Estructura del Proyecto

```
main/
├── src/main/
│   ├── java/
│   │   └── cl/sanosalvo/main/
│   │       ├── controller/         # Controladores MVC y REST
│   │       ├── model/              # Entidades JPA
│   │       ├── repository/         # Repositorios Spring Data
│   │       ├── service/            # Lógica de negocio
│   │       ├── dto/                # Data Transfer Objects
│   │       └── config/             # Configuración (Security, CORS, etc.)
│   └── resources/
│       ├── templates/              # Plantillas Thymeleaf
│       │   ├── auth/               # Login y registro
│       │   └── pets/               # Gestión de mascotas
│       ├── static/
│       │   ├── css/                # Estilos CSS
│       │   └── js/                 # JavaScript (Mapas, etc.)
│       └── application.properties  # Configuración de la app
├── pom.xml                         # Dependencias Maven
├── Dockerfile                      # Imagen Docker
└── docker-compose.yml              # Orquestación de contenedores
```

## Endpoints API REST

### Autenticación (Web Form)
- `GET /auth/login` - Página de login
- `POST /auth/login` - Enviar credenciales
- `GET /auth/register` - Página de registro
- `POST /auth/register` - Registrar usuario
- `POST /auth/logout` - Cerrar sesión

### Usuarios API
- `POST /api/users/register` - Registrar usuario
- `GET /api/users/{id}` - Obtener usuario
- `PUT /api/users/{id}` - Actualizar usuario
- `DELETE /api/users/{id}` - Eliminar usuario

### Mascotas API
- `GET /api/pets/lost` - Listar mascotas perdidas
- `GET /api/pets/found` - Listar mascotas encontradas
- `GET /api/pets/active` - Listar todos los reportes activos
- `POST /api/pets/create/{userId}` - Crear reporte de mascota
- `GET /api/pets/{id}` - Obtener detalle de mascota
- `GET /api/pets/user/{userId}` - Mascotas de un usuario
- `PUT /api/pets/{id}/user/{userId}` - Actualizar mascota
- `DELETE /api/pets/{id}/user/{userId}` - Eliminar mascota
- `PATCH /api/pets/{id}/resolve/user/{userId}` - Marcar como resuelto

## Ejemplo de Uso - API REST

### 1. Registrar Usuario
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "juan",
    "email": "juan@example.com",
    "password": "password123",
    "confirmPassword": "password123",
    "fullName": "Juan Pérez",
    "phoneNumber": "987654321"
  }'
```

### 2. Crear Reporte de Mascota
```bash
curl -X POST http://localhost:8080/api/pets/create/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Luna",
    "type": "gato",
    "color": "Negro",
    "breed": "Siamés",
    "gender": "F",
    "age": 2,
    "status": "LOST",
    "description": "Gato negro perdido en el barrio de Ñuñoa",
    "latitude": -33.4450,
    "longitude": -70.6060,
    "additionalNotes": "Tiene un collar rojo"
  }'
```

### 3. Obtener Mascotas Perdidas
```bash
curl http://localhost:8080/api/pets/lost \
  -H "Content-Type: application/json"
```

## Características de Seguridad

- 🔒 **Contraseñas Encriptadas** con BCrypt
- 🔐 **Autenticación** con Spring Security
- 🛡️ **CORS Configurado** para APIs seguras
- 👤 **Autorización por Roles** (USER, ADMIN)
- 🚫 **CSRF Protection** habilitada

## Sistema de Privacidad de Ubicación

El sistema muestra un **círculo de 5 kilómetros de diámetro** alrededor de la ubicación reportada, en lugar de la ubicación exacta:

- **Rojo** para mascotas PERDIDAS
- **Verde** para mascotas ENCONTRADAS
- Protege la privacidad del dueño
- Los usuarios pueden comunicarse directamente para coordinar encuentros

## Base de Datos

### Modelos Principales

```
┌─────────────┐
│    User     │
├─────────────┤
│ id          │
│ username    │
│ email       │
│ password    │
│ fullName    │
│ phoneNumber │
│ createdAt   │
│ active      │
└─────────────┘
      │
      ├─→ Roles (USER, ADMIN)
      └─→ Pets (1:N)

┌─────────────┐
│    Pet      │
├─────────────┤
│ id          │
│ name        │
│ type        │
│ color       │
│ breed       │
│ gender      │
│ age         │
│ status      │ (LOST, FOUND)
│ latitude    │
│ longitude   │
│ reportedAt  │
│ reportStatus│ (ACTIVE, RESOLVED)
│ user_id     │ (FK)
└─────────────┘
```

## Configuración de Bases de Datos

### Desarrollo (H2 - En memoria)
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
```

### Producción (PostgreSQL)
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/sanos_salvos_db
spring.datasource.username=sanos_user
spring.datasource.password=sanos_password123
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQL10Dialect
```

## Deployment en Producción

### Con Docker Compose
```bash
docker-compose -f docker-compose.yml up -d
```

### Configurar Variables de Entorno
Crea un archivo `.env`:
```
POSTGRES_USER=sanos_user
POSTGRES_PASSWORD=tu_contraseña_segura
JAVA_OPTS=-Xmx1g -Xms512m
```

### Health Check
```bash
curl http://localhost:8080/
```

## Roadmap de Funcionalidades Futuras

- [ ] Notificaciones por email cuando se encuentre una mascota
- [ ] Integración con WhatsApp para alertas
- [ ] Fotos de mascotas en alta resolución
- [ ] Sistema de comentarios entre usuarios
- [ ] Búsqueda avanzada (filtros por tipo, raza, color)
- [ ] Dashboard administrativo
- [ ] Estadísticas de mascotas encontradas
- [ ] Integración con redes sociales

## Solución de Problemas

### Error: "Puerto 8080 ya está en uso"
```bash
# Cambiar puerto en application.properties
server.port=8081
```

### Error: "Base de datos no se inicializa"
```bash
# Limpiar y reconstruir
mvn clean install
mvn spring-boot:run
```

### Docker no funciona
```bash
# Asegurarse que Docker está corriendo
docker ps

# Reconstruir imagen
docker-compose down
docker-compose up --build
```

## Documentación de APIs

La API REST completa está documentada. Puedes hacer requests directamente con cURL o usar herramientas como Postman.

### Formato de Respuestas

**Éxito (200 OK):**
```json
{
  "id": 1,
  "name": "Luna",
  "type": "gato",
  "status": "LOST",
  "latitude": -33.4450,
  "longitude": -70.6060
}
```

**Error (400 Bad Request):**
```json
{
  "error": "Las contraseñas no coinciden"
}
```

## Testing

Ejecutar tests:
```bash
mvn test
```

## Licencia

MIT - Libre para uso y modificación

## Contacto y Soporte

Para reportar bugs o sugerir mejoras:
1. Crea un issue en GitHub
2. Proporciona pasos para reproducir
3. Incluye logs y capturas de pantalla

---

**Hecho con ❤️ para reunir a las mascotas con sus familias**
