FROM gradle:8.14.3-jdk-21-and-24 AS builder
WORKDIR /app

COPY build.gradle.kts settings.gradle.kts ./
COPY gradle ./gradle
RUN gradle build --no-daemon || true

COPY src ./src
RUN gradle bootJar --no-daemon

FROM gcr.io/distroless/java21-debian12
WORKDIR /app

COPY --from=builder /app/build/libs/*.jar app.jar

EXPOSE 3003

ENTRYPOINT ["java","-jar","app.jar"]