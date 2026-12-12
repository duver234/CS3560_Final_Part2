package org.example.client;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
public class BookClient {
    private final String baseUrl;
    private final HttpClient client = HttpClient.newHttpClient();
    public BookClient(String baseUrl) { this.baseUrl = baseUrl; }
    public String searchBooks(String query) { return get("/books/search?query=" + encode(query)); }
    public String getFavorites() { return get("/favorites?userId=1"); }
    public String addFavorite(String bookId) {
        return send("POST", "/favorites", "{\"userId\":1,\"bookId\":\"" + escape(bookId) + "\"}");
    }
    public String removeFavorite(String bookId) {
        return send("DELETE", "/favorites/" + encode(bookId) + "?userId=1", "");
    }
    public String rateBook(String bookId, int score) {
        return send("POST", "/ratings", "{\"userId\":1,\"bookId\":\"" +
                escape(bookId) + "\",\"score\":" + score + "}");
    }
    private String get(String path) { return send("GET", path, ""); }
    private String send(String method, String path, String body) {
        try {
            HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create(baseUrl + path))
                    .header("Content-Type", "application/json");
            HttpRequest request = switch (method) {
                case "POST" -> builder.POST(HttpRequest.BodyPublishers.ofString(body)).build();
                case "DELETE" -> builder.DELETE().build();
                default -> builder.GET().build();
            };
            return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
        } catch (Exception e) { return "Request failed: " + e.getMessage(); }
    }
    private String encode(String value) { return URLEncoder.encode(value, StandardCharsets.UTF_8); }
    private String escape(String value) { return value.replace("\\", "\\\\").replace("\"", "\\\""); }
}
