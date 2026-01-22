FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY target/*.jar app.jar
# Limit memory to fit in Free Tier
ENTRYPOINT ["java", "-Xmx200m", "-jar", "app.jar"]