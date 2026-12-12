package org.example;
import org.example.client.BookClient;
import org.example.client.ConsoleUI;
import org.example.server.BookRecommendationServer;
public class Driver {
    public static void main(String[] args) throws Exception {
        if (args.length > 0 && args[0].equalsIgnoreCase("server")) {
            new BookRecommendationServer(8080).start();
            return;
        }
        new ConsoleUI(new BookClient("http://localhost:8080")).run();
    }
}
