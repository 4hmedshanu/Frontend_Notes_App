# ---------- Build Stage ----------
FROM eclipse-temurin:21-jdk AS build

WORKDIR /app

# Copy Maven wrapper and pom.xml first (for caching dependencies)
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Download dependencies
RUN ./mvnw dependency:go-offline -B

# Copy the rest of the source code
COPY src ./src

# Build the application
RUN ./mvnw clean package -DskipTests


# ---------- Runtime Stage ----------
FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copy only the final JAR from build stage
COPY --from=build /app/target/FRONTENDNOTESAPP.jar /app/FRONTENDNOTESAPP.jar

# Run the Spring Boot app
CMD ["java", "-jar", "/app/FRONTENDNOTESAPP.jar"]
