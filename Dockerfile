# Etapa de build com Maven e JDK 17
FROM maven:3.8.4-openjdk-17 AS build
COPY . .
RUN mvn clean install

# Etapa de execução com JDK 17
FROM eclipse-temurin:17-jdk
COPY --from=build /target/api-credito-1.0.0.jar api-credito-1.0.0.jar
ENV PORT=8080
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "api-credito-1.0.0.jar"]
