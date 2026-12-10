package logic;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import model.GameReview;

public class ManagerTest {

    @Test
    void TC042_testAddReview() {

        Manager manager = new Manager();

        manager.addReview(new GameReview("Fifa 2026", "Smooth gameplay.", "Need an easier mode, i always lose!", 4));

        assertEquals(1, manager.getReviews().size());

        assertEquals("Fifa 2026", manager.getReviews().get(0).getGameName());
        assertEquals("Smooth gameplay.", manager.getReviews().get(0).getPositiveReview());
        assertEquals("Need an easier mode, i always lose!", manager.getReviews().get(0).getNegativeReview());
        assertEquals(4, manager.getReviews().get(0).getGameRating());

    }

    @Test
    void TC043_testSearchForExistingGame() {

        Manager manager = new Manager();

        manager.addReview(new GameReview("Monkey Island", "It is funny!", "It's a long game.", 8));
        manager.addReview(new GameReview("Monkey Island 2", "It is funnier!", "It's a longer game.", 9));
        manager.addReview(new GameReview("Street Fighter 2", "Retro is fun", "Graphics are shocking!", 3));

        ArrayList<GameReview> results = manager.searchForGame("Street Fighter 2");

        assertEquals(1, results.size());

    }

    @Test
    void TC044_testSearchForGameNoMatch() {

        Manager manager = new Manager();

        manager.addReview(new GameReview("Monkey Island", "It is funny!", "It's a long game.", 8));
        manager.addReview(new GameReview("Monkey Island 2", "It is funnier!", "It's a longer game.", 9));
        manager.addReview(new GameReview("Street Fighter 2", "Retro is fun", "Graphics are shocking!", 3));

        ArrayList<GameReview> results = manager.searchForGame("Fifa");

        assertEquals(0, results.size());

    }

    @Test
    void TC045_testSearchPartialMatch() {

        Manager manager = new Manager();

        manager.addReview(new GameReview("Monkey Island", "It is funny!", "It's a long game.", 8));
        manager.addReview(new GameReview("Monkey Island 2", "It is funnier!", "It's a longer game.", 9));
        manager.addReview(new GameReview("Street Fighter 2", "Retro is fun", "Graphics are shocking!", 3));

        ArrayList<GameReview> results = manager.searchForGame("Island");

        assertEquals(2, results.size());

    }

    @Test
    void TC046_testDeleteReview() {

        Manager manager = new Manager();

        manager.addReview(new GameReview("Monkey Island", "It is funny!", "It's a long game.", 8));
        manager.addReview(new GameReview("Monkey Island 2", "It is funnier!", "It's a longer game.", 9));
        manager.addReview(new GameReview("Street Fighter 2", "Retro is fun", "Graphics are shocking!", 3));

        assertEquals(3, manager.getReviews().size());
        assertEquals("Monkey Island", manager.getReviews().get(0).getGameName());
        assertEquals("Monkey Island 2", manager.getReviews().get(1).getGameName());
        assertEquals("Street Fighter 2", manager.getReviews().get(2).getGameName());

        manager.deleteReview(1);

        assertEquals(2, manager.getReviews().size());
        assertEquals("Monkey Island 2", manager.getReviews().get(0).getGameName());
        assertEquals("Street Fighter 2", manager.getReviews().get(1).getGameName());

        assertEquals(0, manager.searchForGame("Monkey Island").size()); //checking if it remains anywhere in the array after deletion

    }

    @Test
    void TC047_testAddMultiReviews() {

        Manager manager = new Manager();

        manager.addReview(new GameReview("Fifa 2026", "Smooth gameplay.", "Need an easier mode, i always lose!", 4));
        manager.addReview(new GameReview("Fifa 2025", "Nice graphics.", "Out of date footballers!", 7));
        manager.addReview(new GameReview("Day of the Tenticle", "Good storyline.", "Graphics could be better!", 6));

        //check number of records stored
        assertEquals(3, manager.getReviews().size());
        //check all game names
        assertEquals("Fifa 2026", manager.getReviews().get(0).getGameName());
        assertEquals("Fifa 2025", manager.getReviews().get(1).getGameName());
        assertEquals("Day of the Tenticle", manager.getReviews().get(2).getGameName());

        //check all positive reviews
        assertEquals("Smooth gameplay.", manager.getReviews().get(0).getPositiveReview());
        assertEquals("Nice graphics.", manager.getReviews().get(1).getPositiveReview());
        assertEquals("Good storyline.", manager.getReviews().get(2).getPositiveReview());

        //check all negative reviews
        assertEquals("Need an easier mode, i always lose!", manager.getReviews().get(0).getNegativeReview());
        assertEquals("Out of date footballers!", manager.getReviews().get(1).getNegativeReview());
        assertEquals("Graphics could be better!", manager.getReviews().get(2).getNegativeReview());

        //check all review ratings
        assertEquals(4, manager.getReviews().get(0).getGameRating());
        assertEquals(7, manager.getReviews().get(1).getGameRating());
        assertEquals(6, manager.getReviews().get(2).getGameRating());

    }

}
