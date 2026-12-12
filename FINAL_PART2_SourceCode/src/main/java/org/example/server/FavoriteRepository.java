package org.example.server;
import org.example.model.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
public class FavoriteRepository {
    private final Map<Integer, List<Book>> favorites = new ConcurrentHashMap<>();
    public List<Book> findByUser(int userId) {
        return new ArrayList<>(favorites.getOrDefault(userId, List.of()));
    }
    public synchronized void add(int userId, Book book) {
        favorites.computeIfAbsent(userId, ignored -> new ArrayList<>())
                .removeIf(saved -> saved.getId().equals(book.getId()));
        favorites.get(userId).add(book);
    }
    public synchronized void remove(int userId, String bookId) {
        favorites.getOrDefault(userId, List.of()).removeIf(book -> book.getId().equals(bookId));
    }
}
