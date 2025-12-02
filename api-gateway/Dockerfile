# ====== Stage 1: build the jar ======
FROM gradle:8-jdk21 AS build

WORKDIR /home/gradle/project

# Copy everything from api-gateway module into the container
COPY . .

# Build the Spring Boot jar
RUN gradle bootJar --no-daemon

# ====== Stage 2: run the jar ======
FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copy the built jar from the build stage
# Use wildcard so it works even if the jar name changes slightly
COPY --from=build /home/gradle/project/build/libs/*.jar app.jar

# Gateway listens on 9000
EXPOSE 9000

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
