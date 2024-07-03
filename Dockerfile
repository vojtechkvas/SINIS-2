FROM openjdk:21-jdk-slim AS build

WORKDIR /app

COPY gradlew .
COPY gradle ./gradle
COPY build.gradle .
COPY settings.gradle .

COPY src ./src

RUN ./gradlew clean build


# runtime image
FROM openjdk:21-jdk-slim

WORKDIR /app

COPY --from=build /app/build/libs/sinis-1.0.0-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

