FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY target/tp8monitoring.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]