package model;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import model.GameReview;

public class GameReviewTest {

    // Junit Test class 1
    @Test
    void testGetGameName(){

    GameReview review = new GameReview("Minecraft", "it's Good", "sometimes it lags", 7);

    assertEquals("Minecraft", review.getGameName());
    
}

}