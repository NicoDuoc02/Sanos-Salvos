# Sanos & Salvos - Guía de Configuración para Producción 🚀

## 1. Variables de Entorno

Crea un archivo `.env` en la raíz del proyecto:

```env
# Base de Datos
POSTGRES_DB=sanos_salvos_db
POSTGRES_USER=sanos_user
POSTGRES_PASSWORD=tu_contraseña_muy_segura_aqui

# Aplicación
JAVA_OPTS=-Xmx1024m -Xms512m
SPRING_PROFILES_ACTIVE=prod

# Base de Datos (URL)
SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/sanos_salvos_db
SPRING_DATASOURCE_USERNAME=sanos_user
SPRING_DATASOURCE_PASSWORD=tu_contraseña_muy_segura_aqui
```

## 2. Archivo application-prod.properties

Crea `src/main/resources/application-prod.properties`:

```properties
# Aplicación
spring.application.name=mascotas-sanos-salvos

# Base de Datos PostgreSQL
spring.datasource.url=${SPRING_DATASOURCE_URL}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA Hibernate
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQL10Dialect
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=false

# Servidor
server.port=8080
server.servlet.context-path=/
server.compression.enabled=true
server.compression.min-response-size=1024

# Logging
logging.level.root=WARN
logging.level.cl.sanosalvo.main=INFO

# Thymeleaf
spring.thymeleaf.cache=true
```

## 3. Ejecutar con Docker Compose

```bash
# Construir e iniciar servicios
docker-compose up -d

# Ver logs
docker-compose logs -f app

# Detener servicios
docker-compose down
```

## 4. Nginx como Reverse Proxy (Opcional)

Crear `nginx/nginx.conf`:

```nginx
upstream sanos_salvos {
    server app:8080;
}

server {
    listen 80;
    server_name _;
    client_max_body_size 10M;

    location / {
        proxy_pass http://sanos_salvos;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

## 5. CI/CD con GitHub Actions

Crear `.github/workflows/deploy.yml`:

```yaml
name: Deploy to Docker

on:
  push:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v3
    
    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'
    
    - name: Build with Maven
      run: mvn clean package -DskipTests
    
    - name: Build Docker image
      run: docker build -t sanos-salvos:${{ github.sha }} .
    
    - name: Deploy
      run: |
        # Agregar comandos de deploy aquí
```

## 6. Monitoreo

Agregar Spring Boot Actuator a `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
```

Endpoints de monitoreo:
- `GET /actuator/health` - Estado de la aplicación
- `GET /actuator/metrics` - Métricas del sistema
- `GET /actuator/env` - Variables de entorno

## 7. Backups Automáticos

Script `backup.sh`:

```bash
#!/bin/bash

BACKUP_DIR="/backups"
DB_NAME="sanos_salvos_db"
DB_USER="sanos_user"
TIMESTAMP=$(date +%Y%m%d_%H%M%S)

docker exec postgres pg_dump -U $DB_USER $DB_NAME | gzip > $BACKUP_DIR/backup_$TIMESTAMP.sql.gz

# Mantener solo últimos 7 días
find $BACKUP_DIR -mtime +7 -delete
```

## 8. SSL/TLS con Let's Encrypt

Usar `certbot`:

```bash
docker run -it --rm \
  -v /etc/letsencrypt:/etc/letsencrypt \
  -v /var/lib/letsencrypt:/var/lib/letsencrypt \
  -p 80:80 \
  certbot/certbot certonly --standalone -d tu-dominio.com
```

---

**¡Tu aplicación está lista para producción! 🎉**
