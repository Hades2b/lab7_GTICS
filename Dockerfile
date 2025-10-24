FROM openjdk:23-ea-17-jdk
VOLUME /tmp
EXPOSE 8080
ADD ./target/Lab7_20221203-0.0.1-SNAPSHOT.jar lab7.jar
ENTRYPOINT ["java", "-jar", "lab7.jar"]