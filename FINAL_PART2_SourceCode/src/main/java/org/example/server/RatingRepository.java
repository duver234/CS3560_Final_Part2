package org.example.server;
import org.example.model.Rating;
import java.util.ArrayList;
import java.util.List;
public class RatingRepository {
    private final List<Rating> ratings = new ArrayList<>();
    public synchronized void save(Rating rating) { ratings.add(rating); }
}
