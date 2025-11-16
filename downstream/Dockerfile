FROM amazoncorretto:17-alpine

USER root

RUN apk add curl

RUN mkdir /app

WORKDIR /app

COPY ./target/downstream-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 8200

CMD java -jar app.jar