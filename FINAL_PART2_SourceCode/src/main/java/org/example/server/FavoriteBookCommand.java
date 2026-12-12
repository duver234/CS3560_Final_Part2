package org.example.server;
import org.example.model.Book;
public class FavoriteBookCommand implements Command {
    private final int userId;
    private final Book book;
    private final FavoriteRepository favorites;
    private final FavoriteEventPublisher events;
    public FavoriteBookCommand(int userId, Book book, FavoriteRepository favorites,
                               FavoriteEventPublisher events) {
        this.userId = userId; this.book = book; this.favorites = favorites; this.events = events;
    }
    @Override public void execute() {
        favorites.add(userId, book);
        events.publish(new FavoriteEvent(userId, book.getTitle()));
    }
}
