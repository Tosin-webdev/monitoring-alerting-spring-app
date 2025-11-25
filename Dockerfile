FROM eclipse-temurin:21-jdk-alpine
EXPOSE 8080
COPY target/*.jar spring-k8s-monitoring.jar
ENTRYPOINT ["java","-jar","/spring-k8s-monitoring.jar"]