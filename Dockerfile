FROM openjdk:21
EXPOSE 8080
ADD target/springboot-train-jar.jar springboot-train-jar.jar
ENTRYPOINT ["java","-jar","/springboot-train-jar.jar"]