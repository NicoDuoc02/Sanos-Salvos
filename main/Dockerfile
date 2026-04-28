# Etapa 1: Construcción
FROM maven:3.9-eclipse-temurin-17 as builder

WORKDIR /app

# Copiar archivos de configuración
COPY pom.xml .

# Descargar dependencias
RUN mvn dependency:go-offline

# Copiar código fuente
COPY src ./src

# Compilar aplicación
RUN mvn clean package -DskipTests

# Etapa 2: Runtime
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Crear usuario no root
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Copiar JAR de la etapa anterior
COPY --from=builder /app/target/*.jar app.jar

# Cambiar propietario
RUN chown -R appuser:appgroup /app

# Cambiar al usuario no root
USER appuser

# Puerto de exposición
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8080/actuator/health || exit 1

# Comando de inicio
ENTRYPOINT ["java", "-jar", "app.jar"]

# Variables de entorno por defecto
ENV JAVA_OPTS="-Xmx512m -Xms256m"
