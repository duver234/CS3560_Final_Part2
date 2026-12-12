package org.example.server;
import org.example.model.Book;
import java.util.List;
public interface BookProvider {
    List<Book> search(String query);
    Book findById(String id);
}
