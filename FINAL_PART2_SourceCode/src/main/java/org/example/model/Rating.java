package org.example.model;
public class Rating {
    private final int userId;
    private final String bookId;
    private final int score;
    public Rating(int userId, String bookId, int score) {
        if (score < 1 || score > 5) throw new IllegalArgumentException("Score must be 1-5.");
        this.userId = userId; this.bookId = bookId; this.score = score;
    }
    public int getUserId() { return userId; }
    public String getBookId() { return bookId; }
    public int getScore() { return score; }
}
