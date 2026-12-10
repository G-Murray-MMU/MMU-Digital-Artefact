package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class GameReviewTest {

    // Junit Tests for GameReview.java
    // TC-040 Checks the GameReview object is correctly created, 
    // constructors store the values correct and getters return the stored values.
    @Test
    void TC040_testGettersHappyPath() {

        GameReview review = new GameReview("Minecraft", "it's Good", "sometimes it lags", 7);

        assertEquals("Minecraft", review.getGameName());
        assertEquals("It's good", review.getPositiveReview());
        assertEquals("Sometimes it lags", review.getNegativeReview());
        assertEquals(7, review.getGameRating());

    }

    // TC-041 Checks values can be updated after the object is created, 
    // setters correctly work and getters update returned values.
    @Test
    void TC041_testSettersHappyPath() {

        GameReview review = new GameReview("Roblox", "it's average", "the graphics", 1);

        review.setGameName("Pacman");
        review.setPositiveReview("It's chompy!");
        review.setNegativeReview("Need more monsters");
        review.setGameRating(10);

        assertEquals("Pacman", review.getGameName());
        assertEquals("It's chompy!", review.getPositiveReview());
        assertEquals("Need more monsters", review.getNegativeReview());
        assertEquals(10, review.getGameRating());

    }

}
