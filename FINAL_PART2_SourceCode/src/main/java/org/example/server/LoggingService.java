package org.example.server;
public class LoggingService implements FavoriteEventListener {
    @Override public void onFavorite(FavoriteEvent event) {
        System.out.println("LOG: User " + event.userId() + " favorited " + event.bookTitle());
    }
}
