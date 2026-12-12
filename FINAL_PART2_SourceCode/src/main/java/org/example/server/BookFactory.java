package org.example.server;
import org.example.model.Book;
public class BookFactory {
    public Book fromOpenLibrary(OpenLibraryBookDTO dto) {
        return new Book(dto.id(), dto.title(), dto.authors(), dto.description());
    }
}
