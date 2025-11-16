FROM amazoncorretto:17-alpine

USER root

RUN apk add curl

RUN mkdir /app

#RUN apk add --update && \
#    apk add wget curl java-common tzdata ca-certificates && \
#    wget -O /etc/apk/keys/amazoncorretto.rsa.pub https://apk.corretto.rsa.pub && \
#    echo "https://apk.corretto.aws/" >> /etc/apk/repositories && \
#    apk update && \
#    apk add amazon-corretto-17

WORKDIR /app

COPY ./target/demo-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 8100

CMD java -jar app.jar