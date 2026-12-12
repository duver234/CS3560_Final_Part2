package org.example.server;

import org.example.model.Book;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class OpenLibraryAdapter implements BookProvider {
    private final String apiUrl;
    private final HttpClient client = HttpClient.newHttpClient();
    private final BookFactory factory;
    public OpenLibraryAdapter() { this(AppConfig.getInstance().getOpenLibraryUrl(), new BookFactory()); }
    public OpenLibraryAdapter(String apiUrl, BookFactory factory) {
        this.apiUrl = apiUrl; this.factory = factory;
    }
    @Override public List<Book> search(String query) {
        try {
            String url = apiUrl + "?q=" + URLEncoder.encode(query, StandardCharsets.UTF_8)
                    + "&limit=10&fields=key,title,author_name,first_sentence";
            HttpRequest request = HttpRequest.newBuilder(URI.create(url)).GET().build();
            String json = client.send(request, HttpResponse.BodyHandlers.ofString()).body();
            return parseBooks(json);
        } catch (Exception e) {
            System.err.println("Open Library request failed: " + e.getMessage());
            return List.of();
        }
    }
    @Override public Book findById(String id) {
        return search(id).stream().filter(book -> book.getId().equals(id)).findFirst().orElse(null);
    }
    private List<Book> parseBooks(String json) {
        List<Book> books = new ArrayList<>();
        String[] entries = json.replace("\r", "").replace("\n", "").split("\\},\\{");
        for (String entry : entries) {
            String key = firstValue(entry, "key");
            String title = firstValue(entry, "title");
            if (key.isBlank() || title.isBlank()) continue;
            books.add(factory.fromOpenLibrary(new OpenLibraryBookDTO(
                    key.replace("/works/", ""), title,
                    firstArrayValue(entry, "author_name"),
                    firstArrayValue(entry, "first_sentence"))));
        }
        return books;
    }
    private String firstValue(String json, String field) {
        String marker = "\"" + field + "\":\"";
        int start = json.indexOf(marker);
        if (start < 0) return "";
        start += marker.length();
        int end = json.indexOf('\"', start);
        return end < 0 ? "" : json.substring(start, end);
    }
    private String firstArrayValue(String json, String field) {
        String marker = "\"" + field + "\":[\"";
        int start = json.indexOf(marker);
        if (start < 0) return "";
        start += marker.length();
        int end = json.indexOf('\"', start);
        return end < 0 ? "" : json.substring(start, end);
    }
}
