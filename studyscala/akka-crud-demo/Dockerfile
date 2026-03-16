# Stage 1: Build
FROM sbtscala/scala-sbt:eclipse-temurin-17.0.4_1.7.1_3.2.0 AS build
WORKDIR /app
COPY . .
# Clean and assembly (fat jar)
RUN sbt clean assembly

# Stage 2: Run
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/scala-3.3.1/akka-crud-backend-assembly-0.1.jar app.jar

EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
