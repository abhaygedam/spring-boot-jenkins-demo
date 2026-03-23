FROM eclipse-temurin:21
WORKDIR /appJen
COPY target/*.jar appJen.jar
EXPOSE 8081

ENTRYPOINT ["java", "-jar", "appJen.jar"]