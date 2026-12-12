package org.example.server;
import org.example.model.Book;
import java.util.List;
public interface RecommendationStrategy {
    List<Book> recommend(int userId);
}
