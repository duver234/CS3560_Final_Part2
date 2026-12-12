package org.example;

import org.example.model.Book;
import org.example.server.BookProvider;
import java.util.List;

public class FakeBookProvider implements BookProvider {
    private final Book book = new Book("OL1", "Dune", "Frank Herbert", "A novel");
    @Override public List<Book> search(String query) { return List.of(book); }
    @Override public Book findById(String id) { return "OL1".equals(id) ? book : null; }
}
