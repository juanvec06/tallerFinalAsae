# Imagen base con JDK 21
FROM eclipse-temurin:21-jdk-alpine

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiar el jar construido 
COPY target/microservicioUsuarios-1.jar app.jar

# Exponer el puerto que la APP usa
EXPOSE 5002

# Comando para ejecutar la app
ENTRYPOINT ["java", "-jar", "app.jar"]