#Maven build
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /application
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
COPY checkstyle.xml ./checkstyle.xml
RUN mvn clean package

#Extract Spring Boot layers
FROM eclipse-temurin:17-jdk AS builder
WORKDIR /application
COPY --from=build /application/target/*.jar application.jar
RUN java -Djarmode=layertools -jar application.jar extract

#Run application
FROM eclipse-temurin:17-jre
WORKDIR /application
COPY --from=builder /application/dependencies/ ./
COPY --from=builder /application/spring-boot-loader/ ./
COPY --from=builder /application/snapshot-dependencies/ ./
COPY --from=builder /application/application/ ./
EXPOSE 8080
ENTRYPOINT ["java", "org.springframework.boot.loader.launch.JarLauncher"]
