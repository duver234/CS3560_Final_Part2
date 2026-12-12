package org.example.server;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.util.concurrent.Executors;
public class BookRecommendationServer {
    private final HttpServer server;
    public BookRecommendationServer(int port) throws Exception {
        BookServiceFacade service = new BookServiceFacade(new OpenLibraryAdapter(),
                new BookRepository(), new FavoriteRepository(), new RatingRepository());
        server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/books/search", new BookController(service));
        server.createContext("/favorites", new FavoriteController(service));
        server.createContext("/ratings", new RatingController(service));
        server.setExecutor(Executors.newFixedThreadPool(4));
    }
    public void start() { server.start(); System.out.println("Server running at http://localhost:" +
            server.getAddress().getPort()); }
    public void stop() { server.stop(0); }
    public static void main(String[] args) throws Exception {
        new BookRecommendationServer(8080).start();
    }
}
