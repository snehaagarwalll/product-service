FROM eclipse-temurin:17

WORKDIR /app

COPY target/*.jar product-service.jar

EXPOSE 8082

ENTRYPOINT ["java","-Dspring.data.mongodb.uri=mongodb://mongodb:27017/productdb","-jar","product-service.jar"]