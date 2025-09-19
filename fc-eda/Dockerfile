FROM golang:1.20

WORKDIR /app/

RUN apt-get update && apt-get install -y librdkafka-dev

COPY . .

RUN go build -o app ./cmd/walletcore && ls -l /app

EXPOSE 8080

CMD ["./app"]