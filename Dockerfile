FROM eclipse-temurin:21-jre
WORKDIR /app

COPY target/demo-0.0.1-SNAPSHOT.jar app.jar

COPY src/main/resources/db /flyway

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
