# syntax=docker/dockerfile:1
# Image de ms-student-service (candidat-service)
# Utilisee pour les 2 instances : 8081 et 8082 (port surcharge via SERVER_PORT)

# Etape 1 : compilation avec Maven
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN --mount=type=cache,target=/root/.m2 mvn -q -B -DskipTests package

# Etape 2 : image d'execution legere
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8081 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
