FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY target/event-booking-0.0.1.jar /app/event-booking-0.0.1.jar
EXPOSE 9090
ENTRYPOINT ["java", "-jar", "/app/event-booking-0.0.1.jar"]