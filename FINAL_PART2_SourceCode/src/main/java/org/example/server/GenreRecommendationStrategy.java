package org.example.server;
import org.example.model.Book;
import java.util.List;
public class GenreRecommendationStrategy implements RecommendationStrategy {
    private final BookProvider provider;
    public GenreRecommendationStrategy(BookProvider provider) { this.provider = provider; }
    @Override public List<Book> recommend(int userId) { return provider.search("fiction"); }
}
