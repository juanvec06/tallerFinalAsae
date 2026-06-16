# Image base para Java 21 con Alpine Linux
FROM eclipse-temurin:21-jdk-alpine

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiar el jar construido al contenedor
COPY target/microservicioProductos-1.jar app.jar

# Exponer el puerto que la aplicación utiliza
EXPOSE 5001

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]