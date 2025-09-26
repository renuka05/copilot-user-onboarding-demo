# Use a lightweight OpenJDK 17 image
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy the built jar file
COPY target/user-onboarding-0.0.1-SNAPSHOT.jar app.jar

# Expose the application port
EXPOSE 8080

# Allow passing JVM options via JAVA_OPTS
ENV JAVA_OPTS=""

# Run the application
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]

