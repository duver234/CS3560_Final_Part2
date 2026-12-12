package org.example.server;
import org.example.model.Book;
import java.util.List;
public class RecommendationService {
    private RecommendationStrategy strategy;
    public RecommendationService(RecommendationStrategy strategy) { this.strategy = strategy; }
    public void setStrategy(RecommendationStrategy strategy) { this.strategy = strategy; }
    public List<Book> recommend(int userId) { return strategy.recommend(userId); }
}
