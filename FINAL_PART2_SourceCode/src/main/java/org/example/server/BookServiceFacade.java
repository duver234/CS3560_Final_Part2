package org.example.server;

import org.example.model.Book;
import org.example.model.Rating;
import java.util.List;

public class BookServiceFacade {
    private final BookProvider provider;
    private final BookRepository books;
    private final FavoriteRepository favorites;
    private final RatingRepository ratings;
    private final RecommendationService recommendations;
    private final CommandInvoker commands = new CommandInvoker();
    private final FavoriteEventPublisher events = new FavoriteEventPublisher();

    public BookServiceFacade(BookProvider provider, BookRepository books,
                             FavoriteRepository favorites, RatingRepository ratings) {
        this.provider = provider; this.books = books; this.favorites = favorites; this.ratings = ratings;
        this.recommendations = new RecommendationService(new GenreRecommendationStrategy(provider));
        events.subscribe(new LoggingService());
        events.subscribe(new RabbitMqEventListener(new RabbitMQPublisher()));
    }
    public List<Book> searchBooks(String query) {
        List<Book> result = provider.search(query);
        result.forEach(books::save);
        return result;
    }
    public Book viewDetails(String bookId) {
        Book local = books.findById(bookId);
        if (local != null) return local;
        Book remote = provider.findById(bookId);
        if (remote != null) books.save(remote);
        return remote;
    }
    public List<Book> getFavorites(int userId) { return favorites.findByUser(userId); }
    public List<Book> getRecommendations(int userId) { return recommendations.recommend(userId); }
    public void favoriteBook(int userId, String bookId) {
        Book book = viewDetails(bookId);
        if (book == null) throw new IllegalArgumentException("Book not found: " + bookId);
        commands.execute(new FavoriteBookCommand(userId, book, favorites, events));
    }
    public void removeFavorite(int userId, String bookId) { favorites.remove(userId, bookId); }
    public void rateBook(int userId, String bookId, int score) { ratings.save(new Rating(userId, bookId, score)); }
}
