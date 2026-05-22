# ===== Stage 1: Build =====
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /workspace

# Cache dependencies
COPY pom.xml .
RUN mvn -B dependency:go-offline

# Build app
COPY src ./src
RUN mvn -B clean package -DskipTests

# ===== Stage 2: Runtime =====
FROM eclipse-temurin:17-jre
WORKDIR /app

# Install curl for healthcheck
RUN apt-get update && apt-get install -y --no-install-recommends curl \
    && rm -rf /var/lib/apt/lists/*

# Create non-root user and writable dirs
RUN groupadd -r zmgroup && useradd -r -g zmgroup zmuser \
    && mkdir -p /app/uploads /app/logs \
    && chown -R zmuser:zmgroup /app

USER zmuser

COPY --from=build --chown=zmuser:zmgroup /workspace/target/*.jar app.jar

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=5s --start-period=40s --retries=3 \
    CMD curl --silent --fail http://localhost:8080/actuator/health || exit 1

ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"

ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar app.jar"]
