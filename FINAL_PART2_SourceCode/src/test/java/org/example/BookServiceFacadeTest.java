package org.example;

import org.example.server.*;

public class BookServiceFacadeTest {
    public static void run() {
        BookServiceFacade service = new BookServiceFacade(
                new FakeBookProvider(), new BookRepository(),
                new FavoriteRepository(), new RatingRepository());
        check(service.searchBooks("dune").size() == 1, "search returns provider results");
        service.favoriteBook(5, "OL1");
        check(service.getFavorites(5).size() == 1, "favorite is saved");
        service.rateBook(5, "OL1", 5);
        service.removeFavorite(5, "OL1");
        check(service.getFavorites(5).isEmpty(), "favorite is removed");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
