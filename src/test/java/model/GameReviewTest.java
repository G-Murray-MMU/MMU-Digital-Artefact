package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junit.jupiter.api.Test;

public class GameReviewTest {

    // Junit Test class 1
    @Test
    void TC001_testGetGameNameMinecraft() {

        GameReview review = new GameReview("Minecraft", "it's Good", "sometimes it lags", 7);

        assertEquals("Minecraft", review.getGameName());
        
    }
    
    @Test
    void TC002_testGetGameNameRoblox() {

        GameReview review = new GameReview("Roblox", "it's Good", "sometimes it lags", 7);

        assertEquals("Roblox", review.getGameName());
        assertNotEquals("Minecraft", review.getGameName());
        
    }

    // Junit Test class 2
    @Test
    void testPositiveReview() {

        GameReview review = new GameReview("Minecraft", "it's Good", "sometimes it lags", 7);

        assertEquals("it's Good", review.getPositiveReview());

    }

}
