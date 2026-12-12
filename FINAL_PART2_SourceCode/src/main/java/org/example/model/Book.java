package org.example.model;

public class Book {
    private final String id;
    private final String title;
    private final String authors;
    private final String description;

    public Book(String id, String title, String authors, String description) {
        this.id = id;
        this.title = title;
        this.authors = authors;
        this.description = description;
    }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthors() { return authors; }
    public String getDescription() { return description; }
    public String toJson() {
        return "{\"id\":\"" + JsonUtil.escape(id) + "\",\"title\":\"" +
                JsonUtil.escape(title) + "\",\"authors\":\"" +
                JsonUtil.escape(authors) + "\",\"description\":\"" +
                JsonUtil.escape(description) + "\"}";
    }
    @Override public String toString() { return title + " by " + authors + " [" + id + "]"; }
}
