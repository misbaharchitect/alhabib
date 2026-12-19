FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY k8-demo-config-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=prd"]
