FROM eclipse-temurin:17-jdk-alpine
MAINTAINER example.com
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","jar","/app.jar"]
