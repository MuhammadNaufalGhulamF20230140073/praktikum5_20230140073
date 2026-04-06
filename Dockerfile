FROM eclipse-temurin:25-jdk
ARG JAR_FILE=target/*.jar
COPY ./target/pertemuan5-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
EXPOSE 9901
