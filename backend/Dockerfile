# Сборка
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Зависимости
COPY pom.xml . 
RUN mvn dependency:go-offline

# Сборка jar
COPY src ./src
RUN mvn clean package -Dmaven.test.skip=true

# Запуск
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 26066


ENTRYPOINT ["java", "-jar", "app.jar"]