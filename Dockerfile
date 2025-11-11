FROM --platform=linux/amd64 amazoncorretto:21
WORKDIR /app
COPY target/dsService-0.0.1-SNAPSHOT.jar /app/dsService-0.0.1-SNAPSHOT.jar
EXPOSE 9002
ENTRYPOINT ["java","-jar","/app/dsService-0.0.1-SNAPSHOT.jar"]
