# Book Recommendation App

## Compile

From this directory:

    javac -encoding UTF-8 -d target/classes (Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object FullName)

## Run the REST server

    java -cp target/classes org.example.Driver server

The server listens on http://localhost:8080.

## Run the terminal client

In a second terminal:

    java -cp target/classes org.example.Driver

Available commands:

    search dune
    favorites
    favorite OL123M
    remove OL123M
    rate OL123M 5
    quit

## Configuration

The Open Library URL defaults to https://openlibrary.org/search.json.

RabbitMQ defaults to http://localhost:15672 and publishes to the book.favorite routing key through the RabbitMQ management API. Set RABBITMQ_URL, RABBITMQ_USER, and RABBITMQ_PASSWORD when RabbitMQ is available. If RabbitMQ is not running, the app logs a safe fallback message and continues.
