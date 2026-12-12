package org.example.server;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.example.model.JsonUtil;
import java.io.IOException;
import java.util.Map;
public class FavoriteController implements HttpHandler {
    private final BookServiceFacade service;
    public FavoriteController(BookServiceFacade service) { this.service = service; }
    @Override public void handle(HttpExchange exchange) throws IOException {
        Map<String, String> query = HttpExchangeUtil.query(exchange);
        try {
            switch (exchange.getRequestMethod().toUpperCase()) {
                case "GET" -> HttpExchangeUtil.respond(exchange, 200,
                        HttpExchangeUtil.listJson(service.getFavorites(Integer.parseInt(query.getOrDefault("userId", "1")))));
                case "POST" -> {
                    String body = HttpExchangeUtil.body(exchange);
                    service.favoriteBook(Integer.parseInt(JsonUtil.field(body, "userId")),
                            JsonUtil.field(body, "bookId"));
                    HttpExchangeUtil.respond(exchange, 201, "{\"message\":\"Favorite saved\"}");
                }
                case "DELETE" -> {
                    String[] parts = exchange.getRequestURI().getPath().split("/");
                    String bookId = parts.length > 2 ? parts[2] : "";
                    service.removeFavorite(Integer.parseInt(query.getOrDefault("userId", "1")), bookId);
                    HttpExchangeUtil.respond(exchange, 200, "{\"message\":\"Favorite removed\"}");
                }
                default -> HttpExchangeUtil.respond(exchange, 405, "{\"error\":\"Unsupported method\"}");
            }
        } catch (Exception e) {
            HttpExchangeUtil.respond(exchange, 400, "{\"error\":\"" + JsonUtil.escape(e.getMessage()) + "\"}");
        }
    }
}
