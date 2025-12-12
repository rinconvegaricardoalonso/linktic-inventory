FROM amazoncorretto:25.0.0-alpine3.22
WORKDIR /app
COPY target/Inventory-0.0.1-SNAPSHOT.jar inventory.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","inventory.jar"]