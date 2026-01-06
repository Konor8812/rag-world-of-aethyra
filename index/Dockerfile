# ============================
# Stage 1 — Use local JAR
# ============================
FROM eclipse-temurin:21-jre-alpine AS local-runtime
WORKDIR /app

ARG MODULE=index
COPY ${MODULE}/build/libs/${MODULE}.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]


# ============================
# Stage 2 — Build with Gradle inside Docker
# ============================
FROM eclipse-temurin:21-jdk-alpine AS docker-build
WORKDIR /workspace

COPY gradlew .
COPY gradle gradle
COPY settings.gradle .
COPY build.gradle .

ARG MODULE=index
COPY ${MODULE} ${MODULE}

RUN chmod +x gradlew
RUN ./gradlew :${MODULE}:bootJar --no-daemon


# ============================
# Stage 3 — Runtime from Docker-built JAR
# ============================
FROM eclipse-temurin:21-jre-alpine AS docker-runtime
WORKDIR /app

ARG MODULE=index
COPY --from=docker-build /workspace/${MODULE}/build/libs/${MODULE}.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
