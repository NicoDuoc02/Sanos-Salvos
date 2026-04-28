# ⚡ Guía de Inicio Rápido - Sanos & Salvos

## 🚀 Opción 1: Ejecución Local (Más Rápida)

### Requisitos
- Java 17+
- Maven 3.9+

### Pasos

```bash
# 1. Ir a la carpeta del proyecto
cd main

# 2. Compilar y ejecutar
mvn clean spring-boot:run
```

✅ **Listo en 2-3 minutos**

La app estará en: http://localhost:8080

#### Credenciales de Prueba:
- Usuario: `admin`
- Contraseña: `admin123`

---

## 🐳 Opción 2: Con Docker (Recomendado para Producción)

### Requisitos
- Docker
- Docker Compose

### Pasos

```bash
# 1. Ir a la carpeta del proyecto
cd main

# 2. Iniciar contenedores
docker-compose up -d

# 3. Ver logs
docker-compose logs -f app
```

✅ **Listo en 5-10 minutos**

La app estará en: http://localhost:8080
Base de datos (PostgreSQL): localhost:5432

---

## 📝 Primer Uso

### 1. Registrarse
- Haz clic en "Registrarse Ahora"
- Completa el formulario

### 2. Reportar Mascota
- Inicia sesión
- Ve a "Reportar Mascota"
- Completa el formulario y selecciona ubicación en el mapa
- Haz clic en "Reportar Mascota"

### 3. Ver Mascotas
- Ve a "Mascotas Perdidas" o "Mascotas Encontradas"
- Verás un mapa con todas las mascotas
- Haz clic en una para ver detalles y contactar al dueño

---

## 🗺️ Cómo Funciona el Mapa

- **Rojo**: Mascotas perdidas
- **Verde**: Mascotas encontradas
- **Círculo azul**: Rango de 5km (zona de búsqueda)
- **Haz clic para seleccionar**: Al reportar una mascota, haz clic en el mapa para marcar la ubicación

---

## 💻 API REST - Ejemplos Rápidos

### Registrar Usuario

```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "usuario1",
    "email": "usuario1@example.com",
    "password": "password123",
    "confirmPassword": "password123",
    "fullName": "Juan Pérez",
    "phoneNumber": "987654321"
  }'
```

### Crear Reporte de Mascota

```bash
curl -X POST http://localhost:8080/api/pets/create/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Peluso",
    "type": "perro",
    "color": "Café",
    "breed": "Pastor Alemán",
    "gender": "M",
    "age": 3,
    "status": "LOST",
    "description": "Perro perdido en Providencia",
    "latitude": -33.4450,
    "longitude": -70.6060,
    "additionalNotes": "Tiene cicatriz en oreja izquierda"
  }'
```

### Ver Mascotas Perdidas

```bash
curl http://localhost:8080/api/pets/lost
```

---

## 🔧 Solución de Problemas

### "Puerto 8080 en uso"
```bash
# Opción 1: Usar otro puerto
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"

# Opción 2: Matar el proceso
lsof -ti:8080 | xargs kill -9
```

### "Clases no encontradas" (Maven)
```bash
mvn clean install
mvn clean spring-boot:run
```

### Docker no funciona
```bash
# Reconstruir imágenes
docker-compose down
docker-compose up --build -d
```

---

## 📂 Estructura de Carpetas

```
Sanos-Salvos/
├── main/                          # Proyecto Principal
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/             # Código Java
│   │   │   └── resources/        # Templates y CSS
│   │   └── test/
│   ├── pom.xml                   # Dependencias
│   ├── Dockerfile                # Imagen Docker
│   └── docker-compose.yml        # Orquestación
├── README.md                      # Este archivo
└── DEPLOYMENT.md                  # Guía de Deployment
```

---

## 🎯 Funcionalidades Principales

✅ Registro y login de usuarios
✅ CRUD completo de mascotas
✅ Mapa interactivo con privacidad
✅ Sistema de notificaciones
✅ API REST para integraciones
✅ Base de datos con PostgreSQL
✅ Docker para deployment
✅ Interfaz responsive
✅ Autenticación y autorización

---

## 📱 Acceder desde Móvil

1. Obtén la IP de tu máquina:
   ```bash
   ipconfig (Windows)
   ifconfig (Mac/Linux)
   ```

2. Accede desde tu móvil:
   ```
   http://TU_IP:8080
   ```

---

## 🆘 ¿Necesitas Ayuda?

1. **Revisar logs**: `docker-compose logs app`
2. **Reiniciar**: `docker-compose restart`
3. **Limpiar todo**: `docker-compose down -v`

---

## ✨ Tips Pro

- Usa la **consola H2** en desarrollo: http://localhost:8080/h2-console
- Las **ubicaciones se guardan como rango de 5km** para privacidad
- Puedes **ver todas las mascotas en el mapa** desde la página principal
- Los **usuarios solo pueden eliminar sus propios reportes**

---

**¡Listo para empezar! 🎉**

Más información en [README_APP.md](./main/README_APP.md)
