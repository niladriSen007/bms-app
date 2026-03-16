# ─── Stage 1: Build ───────────────────────────────────────────────────────────
FROM eclipse-temurin:25-jdk-alpine AS builder
WORKDIR /app

# Copy wrapper and POM first — changes rarely, so dependency layer is cached
COPY mvnw pom.xml ./
COPY .mvn .mvn

# Download all dependencies into the local repo (cached layer)
RUN ./mvnw dependency:go-offline -B -q

# Copy source and build the fat JAR (skip tests; run them in CI separately)
COPY src ./src
RUN ./mvnw package -DskipTests -B -q

# Extract Spring Boot layered JAR for finer-grained image layers
RUN java -Djarmode=layertools -jar target/*.jar extract --destination target/extracted


# ─── Stage 2: Runtime ─────────────────────────────────────────────────────────
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app

# Non-root user — principle of least privilege
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Copy layers from least-to-most frequently changing for optimal cache reuse
COPY --from=builder /app/target/extracted/dependencies/          ./
COPY --from=builder /app/target/extracted/spring-boot-loader/    ./
COPY --from=builder /app/target/extracted/snapshot-dependencies/ ./
COPY --from=builder /app/target/extracted/application/           ./

USER appuser

EXPOSE 8000

ENTRYPOINT ["java", "org.springframework.boot.loader.launch.JarLauncher"]
