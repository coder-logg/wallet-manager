# Stage 1: builder
FROM maven:3-openjdk-17-slim AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean install -DskipTests

# Stage 2: startup
FROM openjdk:17-jdk-slim-buster
WORKDIR /app
COPY --from=builder /app/target/wallet-manager-*.jar /app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]