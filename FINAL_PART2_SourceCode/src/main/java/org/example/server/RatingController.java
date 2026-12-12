package org.example.server;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.example.model.JsonUtil;
import java.io.IOException;
public class RatingController implements HttpHandler {
    private final BookServiceFacade service;
    public RatingController(BookServiceFacade service) { this.service = service; }
    @Override public void handle(HttpExchange exchange) throws IOException {
        if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            HttpExchangeUtil.respond(exchange, 405, "{\"error\":\"POST required\"}"); return;
        }
        try {
            String body = HttpExchangeUtil.body(exchange);
            service.rateBook(Integer.parseInt(JsonUtil.field(body, "userId")),
                    JsonUtil.field(body, "bookId"), Integer.parseInt(JsonUtil.field(body, "score")));
            HttpExchangeUtil.respond(exchange, 201, "{\"message\":\"Rating saved\"}");
        } catch (Exception e) {
            HttpExchangeUtil.respond(exchange, 400, "{\"error\":\"" + JsonUtil.escape(e.getMessage()) + "\"}");
        }
    }
}
