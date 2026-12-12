package org.example;

import org.example.model.Book;
import org.example.server.FavoriteRepository;

public class FavoriteRepositoryTest {
    public static void run() {
        FavoriteRepository repository = new FavoriteRepository();
        Book dune = new Book("OL1", "Dune", "Frank Herbert", "");
        repository.add(5, dune);
        repository.add(5, dune);
        check(repository.findByUser(5).size() == 1, "duplicate favorites are replaced");
        repository.remove(5, "OL1");
        check(repository.findByUser(5).isEmpty(), "favorite can be removed");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
