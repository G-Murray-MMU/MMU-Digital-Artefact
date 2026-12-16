/*
* Manager stores and manages all game reviews.
* This class adds, searches, retrieves and deletes reviews.
* It also saves and loads all reviews to/from file  
 */
package logic;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import model.GameReview;

public class Manager {

    // Creates all game reviews entered by the users in this array
    private final ArrayList<GameReview> _reviewOfGames;  // set as final to prevent it being reassigned in future.

    // Creates the constructors to store the game reviews
    public Manager() {
        this._reviewOfGames = new ArrayList<>();
    }

    // Adds a new game review object to the list of stored reviews
    public void addReview(GameReview review) {
        _reviewOfGames.add(review);
    }

    // returns all reviews stored in the array list
    public ArrayList<GameReview> getReviews() {
        return this._reviewOfGames;
    }

    // Searches all games and returns all games that match a chosen search term
    public ArrayList<GameReview> searchForGame(String gameName) {

        ArrayList<GameReview> matchingGames = new ArrayList<>();

        // Checks all reviews for a partial match
        for (GameReview review : _reviewOfGames) {
            if (review.getGameName().toLowerCase().contains(gameName.toLowerCase())) {
                matchingGames.add(review); // adding each game that matches search term

            }

        }
        return matchingGames;
    }

    // Deletes a review
    public void deleteReview(int reviewNumber) {

        _reviewOfGames.remove(reviewNumber - 1);

    }

    // Saves all reviews to a text file
    public void saveToFile() {
        try {
            File reviewFile = new File("reviewDataFile.txt");
            if (reviewFile.createNewFile()) {
                System.out.println("Save file created!");
            } else {
                System.out.println("Save file already exists!");
            }

            FileWriter saveFileWrite = new FileWriter(reviewFile);
            for (GameReview review : _reviewOfGames) {

                String reviewLine = (review.getGameName() + "|" + review.getPositiveReview() + "|" + review.getNegativeReview() + "|" + review.getGameRating() + "\n");
                saveFileWrite.write(reviewLine);

            }
            saveFileWrite.close();

        } catch (IOException e) {
            System.out.println("An error occurred!");
            ErrorLog.logError("Manager: Line 81 - An error occurred!");

        }
    }

    // Loads all reviews from file back into the ArrayList
    public void loadFromFile() {
        _reviewOfGames.clear();

        try {
            File reviewFile = new File("reviewDataFile.txt");
            Scanner loadReader = new Scanner(reviewFile);
            while (loadReader.hasNextLine()) {

                String data = loadReader.nextLine();
                String[] partsOfData = data.split("\\|");
                int gameRating = Integer.parseInt(partsOfData[3]);
                GameReview review = new GameReview(partsOfData[0], partsOfData[1], partsOfData[2], gameRating);
                _reviewOfGames.add(review);

            }

            System.out.println("Data loaded successfully.");
            loadReader.close();

        } catch (FileNotFoundException e) {

            System.out.println("File not found!");
            ErrorLog.logError("Manager: Line 109 - File not found!");
        }

    }

}
