FROM openjdk:21-jdk-slim AS build

RUN useradd -m builder

WORKDIR /app

RUN apt-get update

# Copy Gradle files
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle .
COPY settings.gradle .


# Ensure Gradle wrapper has execution permissions
RUN chmod +x gradlew
# Download dependencies first (separate layer for better caching)
RUN ./gradlew dependencies --no-daemon || true


COPY src ./src




RUN ./gradlew clean --no-daemon
RUN ./gradlew test
RUN ./gradlew build --no-daemon





# Runtime image
FROM openjdk:21-jdk-slim AS run


# Create and use a non-root user
RUN useradd -m appuser
USER appuser

WORKDIR /app

COPY --from=build /app/build/libs/sinis-*-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
