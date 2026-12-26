
# Stage 1: Build Spring Boot application
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY . .

RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

# Stage 2: Run application
FROM eclipse-temurin:21-jre

WORKDIR /app

# Install TiDB SSL certificate
COPY src/main/resources/certs/isrgrootx1.pem /tmp/isrgrootx1.pem

RUN keytool -importcert -cacerts -storepass changeit \
    -noprompt -alias tidb-root-x1 \
    -file /tmp/isrgrootx1.pem \
    && rm /tmp/isrgrootx1.pem

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
