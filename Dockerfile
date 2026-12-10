FROM eclipse-temurin:24-jre-alpine
WORKDIR /app
COPY build/libs/*-SNAPSHOT.jar app.jar
EXPOSE 8080
<<<<<<< Updated upstream:Dockerfile
ENTRYPOINT ["java", "-jar", "app.jar"]
=======
ENTRYPOINT ["java", "-Xmx180m", "-Xms128m", "-XX:+UseSerialGC", "-jar", "app.jar", "--server.port=8080"]
>>>>>>> Stashed changes:DockerFile
