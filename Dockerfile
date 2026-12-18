FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY target/torneo.jar /app/torneo.jar
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/torneo.jar"]
