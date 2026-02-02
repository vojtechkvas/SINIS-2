FROM eclipse-temurin:21-jdk AS build

RUN apt-get update

RUN useradd -m -u 1001 builder
USER builder

WORKDIR /app


# Copy Gradle files
COPY --chown=builder:builder gradlew .
COPY --chown=builder:builder gradle ./gradle
COPY --chown=builder:builder build.gradle .
COPY --chown=builder:builder settings.gradle .


# Ensure Gradle wrapper has execution permissions
RUN chmod +x gradlew
# Download dependencies first (separate layer for better caching)

RUN ./gradlew dependencies --no-daemon --parallel


COPY --chown=builder:builder src ./src




##   RUN ./gradlew clean --no-daemon
RUN ./gradlew test --no-daemon --parallel
RUN ./gradlew build --no-daemon --parallel -x test





# Runtime image

FROM eclipse-temurin:21-jdk AS runtime

# Create and use a non-root user
RUN useradd -m -u 1001 appuser
USER appuser

WORKDIR /app
COPY --from=build --chown=appuser:appuser /app/build/libs/*-SNAPSHOT.jar app.jar

HEALTHCHECK --interval=30s --timeout=3s --start-period=30s --retries=3 \
     CMD curl -f http://localhost:8080/actuator/health || exit 1


EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
