FROM openjdk:21-jdk-slim AS build

WORKDIR /app

# Copy Gradle files
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle .
COPY settings.gradle .

COPY src ./src

# Ensure Gradle wrapper has execution permissions
RUN chmod +x gradlew


RUN ./gradlew clean
## RUN ./gradlew test
RUN ./gradlew build --no-daemon

# Runtime image
FROM openjdk:21-jdk-slim AS run

WORKDIR /app

COPY --from=build /app/build/libs/sinis-1.0.0-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
