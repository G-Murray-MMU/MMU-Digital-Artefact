import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class GameReviewTest {

    // Junit Test class 1
    @Test
    void testGetGameName(){

    GameReview review = new GameReview("Minecraft", "it's Good", "sometimes it lags", 7);

    assertEquals("Minecraft", review.getGameName());
    
}

}