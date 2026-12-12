package org.example.server;
public class RabbitMqEventListener implements FavoriteEventListener {
    private final RabbitMQPublisher publisher;
    public RabbitMqEventListener(RabbitMQPublisher publisher) { this.publisher = publisher; }
    @Override public void onFavorite(FavoriteEvent event) { publisher.publish(event); }
}
