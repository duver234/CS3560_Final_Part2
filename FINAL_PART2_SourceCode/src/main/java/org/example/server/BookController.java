package org.example.server;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
public class BookController implements HttpHandler {
    private final BookServiceFacade service;
    public BookController(BookServiceFacade service) { this.service = service; }
    @Override public void handle(HttpExchange exchange) throws IOException {
        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            HttpExchangeUtil.respond(exchange, 405, "{\"error\":\"GET required\"}"); return;
        }
        String query = HttpExchangeUtil.query(exchange).getOrDefault("query", "");
        HttpExchangeUtil.respond(exchange, 200, HttpExchangeUtil.listJson(service.searchBooks(query)));
    }
}
