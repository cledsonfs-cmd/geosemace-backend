# ============== BUILD =================
FROM maven:3.9.6-amazoncorretto-21 AS build

ARG MAVEN_PROFILE=dev

WORKDIR /workspace

# Copiar mvnw e wrapper corretamente
COPY mvnw .
COPY .mvn .mvn

COPY pom.xml .
COPY src src

# Garantir permissões
RUN chmod +x mvnw

# Build
RUN ./mvnw clean package -P${MAVEN_PROFILE} -Dmaven.test.skip -Daot.skip=true

# ============== RUNTIME =================
FROM eclipse-temurin:21-jre

ENV TZ="America/Fortaleza"
WORKDIR /app
EXPOSE 8101

COPY --from=build /workspace/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
