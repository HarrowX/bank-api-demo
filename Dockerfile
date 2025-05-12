# Этап сборки с официальным образом Maven
FROM maven:3.9-eclipse-temurin-21 as builder

WORKDIR /app
COPY . .
RUN mvn package -DskipTests -B

# Финальный образ
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]