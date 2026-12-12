package org.example.server;

import org.example.model.JsonUtil;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class RabbitMQPublisher {
    private final String rabbitMqUrl;
    private final HttpClient client = HttpClient.newHttpClient();
    public RabbitMQPublisher() { this(AppConfig.getInstance().getRabbitMqUrl()); }
    public RabbitMQPublisher(String rabbitMqUrl) { this.rabbitMqUrl = rabbitMqUrl; }

    public void publish(FavoriteEvent event) {
        String message = "{\"userId\":" + event.userId() + ",\"bookTitle\":\""
                + JsonUtil.escape(event.bookTitle()) + "\"}";
        try {
            URI endpoint = URI.create(rabbitMqUrl + "/api/exchanges/%2F/amq.default/publish");
            String credentials = System.getenv().getOrDefault("RABBITMQ_USER", "guest") + ":" +
                    System.getenv().getOrDefault("RABBITMQ_PASSWORD", "guest");
            String body = "{\"properties\":{},\"routing_key\":\"book.favorite\","
                    + "\"payload\":\"" + JsonUtil.escape(message) + "\",\"payload_encoding\":\"string\"}";
            HttpRequest request = HttpRequest.newBuilder(endpoint)
                    .header("Authorization", "Basic " + Base64.getEncoder().encodeToString(
                            credentials.getBytes(StandardCharsets.UTF_8)))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body)).build();
            client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("RabbitMQ event published: " + message);
        } catch (Exception e) {
            System.out.println("RabbitMQ unavailable; event retained in local log: " + message);
        }
    }
}
