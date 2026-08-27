FROM eclipse-temurin:25
LABEL authors="Zin Moh Moh Zaw"
COPY ./target/classes/com /tmp/com
WORKDIR /tmp
ENTRYPOINT ["java", "com.testproject.Main"]


