# Book Recommendation App UML Design

The UML is in book-recommendation-uml.puml. It contains a class diagram and a sequence diagram for the main terminal-client request flows. Render it with any PlantUML viewer.

## Architecture

The program is intentionally small and split into three deployable areas:

- Terminal client: Driver starts ConsoleUI; BookClient sends HTTP requests to the server.
- Book server: REST controllers expose the required endpoints and delegate to BookServiceFacade.
- Separate logging service: RabbitMQ carries a favorite event from the server to LoggingService.

The server calls the Open Library REST API through OpenLibraryAdapter. This keeps external API details out of the rest of the application.

## REST API

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /books/search?query=dune | Search books using Open Library |
| GET | /favorites?userId=5 | Return a user's favorite books |
| POST | /favorites | Favorite a book and publish a message |
| DELETE | /favorites/{id} | Remove a favorite |
| POST | /ratings | Save a 1–5 book rating |

BookServiceFacade also supports viewing details, reading-list operations, and basic recommendations. A reading list can use the same repository style as favorites without adding another distributed service.

## Seven design patterns

1. Singleton — AppConfig  
   AppConfig.getInstance() provides one shared source for the Open Library URL and RabbitMQ connection settings.

2. Factory Method — BookFactory  
   BookFactory.fromOpenLibrary(...) converts an Open Library DTO into the application's Book object.

3. Adapter — OpenLibraryAdapter  
   The application depends on the simple BookProvider interface, while the adapter translates it into Open Library HTTP calls.

4. Facade — BookServiceFacade  
   Controllers have one simple entry point for each use case. The facade coordinates repositories, recommendations, commands, and events.

5. Strategy — RecommendationStrategy  
   GenreRecommendationStrategy and PopularityRecommendationStrategy provide two basic recommendation algorithms. The service can switch between them without changing controllers.

6. Command — FavoriteBookCommand  
   Favoriting a book is packaged as a command and executed by CommandInvoker, keeping the favorite operation together.

7. Observer — FavoriteEventPublisher and LoggingService  
   The publisher announces a FavoriteEvent. RabbitMQ carries it to the logging service, which records messages such as User 5 favorited Dune.

## File organization

Each UML class/interface is intended to have its own Java file:

    src/
      client/Driver.java
      client/ConsoleUI.java
      client/BookClient.java
      server/BookRecommendationServer.java
      server/BookController.java
      server/FavoriteController.java
      server/RatingController.java
      server/BookServiceFacade.java
      server/AppConfig.java
      server/BookFactory.java
      server/OpenLibraryAdapter.java
      server/RecommendationStrategy.java
      server/GenreRecommendationStrategy.java
      server/PopularityRecommendationStrategy.java
      server/FavoriteBookCommand.java
      server/FavoriteEventPublisher.java
      logging/LoggingService.java
      model/Book.java
      model/User.java
      model/Rating.java

Driver.java is the only entry point for the terminal client. The logging service can have its own small startup class when deployed separately.
