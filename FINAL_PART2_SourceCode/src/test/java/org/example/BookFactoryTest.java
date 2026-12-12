package org.example;

import org.example.model.Book;
import org.example.server.BookFactory;
import org.example.server.OpenLibraryBookDTO;

public class BookFactoryTest {
    public static void run() {
        Book book = new BookFactory().fromOpenLibrary(
                new OpenLibraryBookDTO("OL1", "Dune", "Frank Herbert", "A science-fiction novel"));
        check("OL1".equals(book.getId()), "factory preserves book id");
        check("Dune".equals(book.getTitle()), "factory preserves title");
        check("Frank Herbert".equals(book.getAuthors()), "factory preserves author");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
