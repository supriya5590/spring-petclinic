# Step 1: Use a lightweight OpenJDK runtime base image
FROM eclipse-temurin:17-jre-alpine

# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the packaged JAR file from your build directory into the container
# For Maven: use target/*.jar
# For Gradle: use build/libs/*.jar
COPY target/*.jar app.jar

# Step 4: Expose the standard Spring Boot embedded Tomcat port
EXPOSE 8080

# Step 5: Execute the JAR file when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]