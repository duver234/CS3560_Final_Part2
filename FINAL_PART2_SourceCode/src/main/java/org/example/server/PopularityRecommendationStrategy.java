package org.example.server;
import org.example.model.Book;
import java.util.List;
public class PopularityRecommendationStrategy implements RecommendationStrategy {
    private final BookProvider provider;
    public PopularityRecommendationStrategy(BookProvider provider) { this.provider = provider; }
    @Override public List<Book> recommend(int userId) { return provider.search("bestseller"); }
}
