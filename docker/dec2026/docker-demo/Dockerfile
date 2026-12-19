FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=prd"]
#docker run -d -p 8080:80808 dockerdemo:1.0 -> java -jar app.jar --spring.profiles.active=prd