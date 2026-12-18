FROM eclipse-temurin:25-jre-alpine
COPY target/boutique.jar /app.jar
USER 1000
ENTRYPOINT ["java", "-jar", "/app.jar"]
