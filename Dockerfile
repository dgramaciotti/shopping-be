FROM maven:3.9.9-eclipse-temurin-23-alpine AS builder
WORKDIR /workspace/app

COPY pom.xml .
COPY src ./src

RUN mvn clean package

# runtime
FROM eclipse-temurin:23-jre
WORKDIR /app

COPY --from=builder /workspace/app/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
