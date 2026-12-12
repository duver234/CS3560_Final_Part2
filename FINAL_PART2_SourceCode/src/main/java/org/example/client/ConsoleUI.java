package org.example.client;
import java.util.Scanner;
public class ConsoleUI {
    private final BookClient client;
    public ConsoleUI(BookClient client) { this.client = client; }
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Book Recommendation App");
            System.out.println("Commands: search <terms>, favorites, favorite <id>, remove <id>, rate <id> <1-5>, quit");
            while (true) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) return;
                String line = scanner.nextLine().trim();
                if (line.equalsIgnoreCase("quit")) return;
                String[] parts = line.split("\\s+", 3);
                if (parts.length == 0) continue;
                switch (parts[0].toLowerCase()) {
                    case "search" -> System.out.println(client.searchBooks(parts.length > 1 ? line.substring(7) : ""));
                    case "favorites" -> System.out.println(client.getFavorites());
                    case "favorite" -> System.out.println(client.addFavorite(parts[1]));
                    case "remove" -> System.out.println(client.removeFavorite(parts[1]));
                    case "rate" -> System.out.println(client.rateBook(parts[1], Integer.parseInt(parts[2])));
                    default -> System.out.println("Unknown command.");
                }
            }
        }
    }
}
