# =============================================
# ETAPA 1: BUILD
# Usamos Maven + JDK 17 para compilar el proyecto
# =============================================
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copiamos primero el pom.xml para aprovechar el cache de Docker
# (si no cambias dependencias, no vuelve a descargarlas)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiamos el resto del código fuente
COPY src ./src

# Compilamos y empaquetamos (saltamos tests para build más rápido)
RUN mvn clean package -DskipTests

# =============================================
# ETAPA 2: RUN
# Imagen más ligera solo con JRE para ejecutar
# =============================================
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copiamos solo el JAR generado en la etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Puerto que expone la app (debe coincidir con server.port)
EXPOSE 8080

# Comando para iniciar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]