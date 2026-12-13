FROM maven:3.9.16-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
COPY src/main/ src/main/
RUN mvn -B -DskipTests package && cp target/BoardingHomeProject-*.jar /app.jar

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app.jar ./app.jar
ENV FILE_UPLOAD_DIR=/tmp/boardinghome-uploads
EXPOSE 10000
USER 10001:10001
ENTRYPOINT ["sh", "-c", "exec java -Xmx256m -jar /app/app.jar --server.address=0.0.0.0 --server.port=${PORT:-10000}"]
