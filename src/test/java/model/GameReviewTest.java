package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class GameReviewTest {

    // Junit Test class 1
    @Test
    void TC001_testGettersHappyPath() {

        GameReview review = new GameReview("Minecraft", "it's Good", "sometimes it lags", 7);

        assertEquals("Minecraft", review.getGameName());
        assertEquals("it's Good", review.getPositiveReview());
        assertEquals("sometimes it lags", review.getNegativeReview());
        assertEquals(7, review.getGameRating());

        
    }
    
    @Test
    void TC002_testGetGameName() {

        GameReview review = new GameReview("Roblox", "it's Good", "sometimes it lags", 7);

        assertEquals("Roblox", review.getGameName());
        
    }

    // Junit Test class 2
    @Test
    void testPositiveReview() {

        GameReview review = new GameReview("Minecraft", "it's Good", "sometimes it lags", 7);

        assertEquals("it's Good", review.getPositiveReview());

    }

}
