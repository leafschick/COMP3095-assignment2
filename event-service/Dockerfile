# ---------- Build stage ----------
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# copy Gradle wrapper and build files
COPY gradlew settings.gradle.kts build.gradle.kts ./
COPY gradle ./gradle

# copy source
COPY src ./src

# build the jar
RUN chmod +x gradlew
RUN ./gradlew bootJar --no-daemon

# ---------- Runtime stage ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

# copy built jar
COPY --from=build /app/build/libs/*.jar app.jar

# run spring boot
ENTRYPOINT ["java","-jar","/app/app.jar"]
