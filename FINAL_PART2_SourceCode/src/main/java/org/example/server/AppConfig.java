package org.example.server;
public final class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();
    private final String openLibraryUrl = System.getenv().getOrDefault(
            "OPEN_LIBRARY_URL", "https://openlibrary.org/search.json");
    private final String rabbitMqUrl = System.getenv().getOrDefault(
            "RABBITMQ_URL", "http://localhost:15672");
    private AppConfig() {}
    public static AppConfig getInstance() { return INSTANCE; }
    public String getOpenLibraryUrl() { return openLibraryUrl; }
    public String getRabbitMqUrl() { return rabbitMqUrl; }
}
