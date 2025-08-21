# Stage 1: Build the application using Maven
FROM openjdk:21-jdk-slim as build

WORKDIR /app

# Copy the mvnw script and make it executable
COPY mvnw .
COPY .mvn/ .mvn/
RUN chmod +x mvnw

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN ./mvnw dependency:go-offline

# Copy source code and build the application
COPY src ./src
RUN ./mvnw clean package -DskipTests

# Stage 2: Create a minimal image to run the application
FROM openjdk:21-jdk-slim

WORKDIR /app

# Copy the built JAR file from the build stage
COPY --from=build /app/target/invoicegenapi-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

