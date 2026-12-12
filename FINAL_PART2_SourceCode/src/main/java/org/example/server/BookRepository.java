package org.example.server;
import org.example.model.Book;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
public class BookRepository {
    private final Map<String, Book> books = new ConcurrentHashMap<>();
    public Book findById(String id) { return books.get(id); }
    public void save(Book book) { books.put(book.getId(), book); }
}
