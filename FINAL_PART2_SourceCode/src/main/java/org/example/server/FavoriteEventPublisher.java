package org.example.server;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
public class FavoriteEventPublisher {
    private final List<FavoriteEventListener> listeners = new CopyOnWriteArrayList<>();
    public void subscribe(FavoriteEventListener listener) { listeners.add(listener); }
    public void publish(FavoriteEvent event) { listeners.forEach(listener -> listener.onFavorite(event)); }
}
