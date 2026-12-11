/* 
* Main program for the Game Review System.
* This class contains the main menu and user interaction
* logic. It works with the manager class to store and 
* retrieve reviews and uses GameReview.java class to create.
* game review objects.
*/

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import logic.ErrorLog;
import logic.Manager;
import model.GameReview;

public class GameReviewProgram {

            public static String[] colour = {
            "\u001B[31m", // red 0
            "\u001B[32m", // green 1
            "\u001B[33m", // yellow 2
            "\u001B[37m", // white 3
            "\u001B[34m", // blue 4
            "\u001B[0m" // reset 5
        };

    public static void main(String[] args) {
        int choice = 0;
        boolean continueProgram = true;
        String continueYN;

        // Creates scanner object for user input
        Scanner scanner = new Scanner(System.in);
        // Creating Manager object to store and manage the reviews
        Manager appManager = new Manager();

        while (continueProgram) { // While Loop for Main menu
            do {
                // Main menu
                System.out.println(colour[1] + "Welcome!  Please select from the following options: ");
                System.out.println("1. Add a review");
                System.out.println("2. View all reviews");
                System.out.println("3. Search for a review");
                System.out.println("4. Delete a review");
                System.out.println("5. Save all reviews");
                System.out.println("6. Load all reviews");
                System.out.println("7. Delete log file");
                System.out.println("8. Exit" + colour[5]);
                System.out.println(colour[4] + "Press 1, 2, 3, 4, 5, 6, 7 or 8 and press enter" + colour[5]);
                try {
                    choice = scanner.nextInt();
                    scanner.nextLine();
                    if (!(choice >= 1 && choice <= 7)) {
                        System.out.println(colour[0] + choice + " is an incorrect entry." + colour[5]);
                        choice = 0;
                        ErrorLog.logError("Line 56 - " + choice + " is an incorrect entry.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println(colour[0] + "Incorrect entry."+ colour[5]);
                    choice = 0; // resetting choice to stop an invalid choice staying in the memory.
                    scanner.nextLine();
                    ErrorLog.logError("Line 62 - Incorrect entry.");
                }

            } while (!(choice >= 1 && choice <= 7));
            System.out.println(colour[2] + "You chose " + choice + colour[5]);

            switch (choice) {
                case 1:
                    addReview(scanner, appManager);
                    break;

                case 2:
                    viewReviews(appManager);
                    break;

                case 3:
                    searchReviews(scanner, appManager);
                    break;

                case 4:
                    deleteReview(scanner, appManager);
                    break;

                case 5:
                    saveAllReviews(appManager);
                    break;

                case 6:
                    loadAllReviews(appManager);
                    break;

                case 7:
                    ErrorLog.deleteLog();
                    break;    

                case 8:
                    System.out.println(colour[2] + "Thank you for using our Game Review system. Goodbye!" + colour[5]);
                    return;

                default:
                    System.out.println(colour[0] + "Error! Incorrect choice!" + colour[5]);
                    ErrorLog.logError("Line 99 - Error! Incorrect choice!");
                    break;
            }
            // do while to loop "do you want to continue"
            do {
                System.out.println(colour[1] + "do you want to continue? y/n"+ colour[5]);
                continueYN = scanner.nextLine();
            } while ((!continueYN.toLowerCase().equals("y")) && (!continueYN.toLowerCase().equals("n")));
            if (continueYN.equals("y")) {
                continueProgram = true;
            } else {
                continueProgram = false;

            }

        }

        System.out.println(colour[2] + "This code has now ended.  Goodbye!" + colour[5]);

        scanner.close();
    }
    // Add review method for adding a game review.
    private static void addReview(Scanner reviewScanner, Manager manager) {
        // Add game name
        String gameName;
        do {
            System.out.println(colour[1] + "Please enter the computer game you wish to review." + colour[5]);
            gameName = reviewScanner.nextLine();
        } while (gameName.equals(""));
        System.out.println("You are reviewing " + gameName + ". Good choice!");
        // Add positive review
        String positiveReview;
        do {
            System.out.println(colour[1] + "Tell me, what do you enjoy about " + gameName + "?" + colour[5]);
            positiveReview = reviewScanner.nextLine();
        } while (positiveReview.equals(""));
        System.out.println("Interesting...");
        // Add negative review
        String negativeReview;
        do {
            System.out.println(colour[1] + "If you created it, what do you think you could do to improve it?" + colour[5]);
            negativeReview = reviewScanner.nextLine();
        } while (negativeReview.equals(""));
        System.out.println("That's great.  Thanks.");
        // Add game rating
        String ratingInput;
        int gameRating = 0;
        do {
            System.out.println(colour[1] + "How many Stars would you rate it on a scale of 1-10, 1 being awful, 10 being the best!" + colour[5]);
            ratingInput = reviewScanner.nextLine();
            try {   // Try, catch to catch out invalid input outwith integer values
                gameRating = Integer.parseInt(ratingInput);
                if (!(gameRating >= 1 && gameRating <= 10)) {
                    System.out.println(colour[0] + gameRating + " is an incorrect entry." + colour[5]);
                }
            } catch (InputMismatchException e) {
                System.out.println(colour[0] + "Incorrect entry." + colour[5]);
                ErrorLog.logError("Line 156 - Incorrect entry.");
                reviewScanner.nextLine();
            } catch (NumberFormatException e){
                System.out.println(colour[0] + "Incorrect entry." + colour[5]);
                ErrorLog.logError("Line 160 - Incorrect entry.");
            }

        } while (!(gameRating >= 1 && gameRating <= 10));
        System.out.println(colour[2] + "You chose " + gameRating + colour[5]);

        // Create object to hold reviews
        GameReview review = new GameReview(gameName, positiveReview, negativeReview, gameRating);

        // Add review to arrayList
        manager.addReview(review);

        System.out.println("Perfect.");

    }

    // Views all reviews held in the arrayList
    private static void viewReviews(Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println(colour[0] + "There are no reviews to view." + colour[5]);
            ErrorLog.logError("Line 181 - There are no reviews to view.");
            return;
        }

        System.out.println(colour[2] + "------------------------------------");
        System.out.println("--------" + colour[4] + "GAME REVIEW SYSTEM" + colour[2] + "----------");
        System.out.println("------------------------------------" + colour[5]);
        for (int i = 0; i < manager.getReviews().size(); i++) {
            GameReview review = manager.getReviews().get(i);
            System.out.println("");
            System.out.println(colour[1] + "------------------------------------");
            System.out.println("------ " + colour[2]+ "Record #" + colour[5] + (i + 1) + "------");
            System.out.println(colour[2] + "Game: " + colour[5] + review.getGameName());
            System.out.println(colour[2] + "Pros: " + colour[5] + review.getPositiveReview());
            System.out.println(colour[2] + "Cons: " + colour[5] + review.getNegativeReview());
            System.out.println(colour[2] + "Rated: " + colour[5] + review.getGameRating() + " stars!");
            System.out.println(colour[1] + "-----------------------------------" + colour[5]);
            System.out.println("");

        }

    }

    // Searches arrayList for entered search term
    private static void searchReviews(Scanner searchScanner, Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println(colour[0] + "There are no reviews to search." + colour[5]);
            ErrorLog.logError("Line 209 - There are no reviews to search.");
            return;
        }

        String searchGameString;
        do {
            System.out.println(colour[1] + "Please enter the game name you wish to search for:" + colour[5]);
            searchGameString = searchScanner.nextLine();
        } while (searchGameString.equals(""));
        System.out.println(colour[4] + "Searching for " + searchGameString + "..." + colour[5]);

        ArrayList<GameReview> reviews = manager.searchForGame(searchGameString);

        if (!reviews.isEmpty()) {
            for (GameReview review : reviews) {
                System.out.println("");
                System.out.println(colour[2] + "------------------------------------");
                System.out.println("---- Review of: "+ colour[4] + review.getGameName() + colour[2] + " ----");
                System.out.println(colour[2] + "Pros: "+ colour[4] + review.getPositiveReview());
                System.out.println(colour[2] + "Cons: " + colour[4] + review.getNegativeReview());
                System.out.println(colour[2] + "Rated: " + colour[4] + review.getGameRating());
                System.out.println(colour[2] + "------------------------------------" + colour[5]);
            }
        } else {
            System.out.println(colour[0] + "Sorry, review not found." + colour[5]);
            ErrorLog.logError("Line 234 - Review not found.");
        }

    }

    // Delete a review logic
    private static void deleteReview(Scanner deleteScanner, Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println(colour[0] + "There are no reviews to delete."+ colour[5]);
            ErrorLog.logError("Line 244 -There are no reviews to delete.");
            return;
        }
        // viewReview method used to list all reviews with review numbers
        viewReviews(manager); // Removed duplicate code by referencing to viewReviews method
        
        // Initialising variables
        int deleteReviewRecordNumber = 0;
        int totalReviews = manager.getReviews().size();
        String deleteConfirm;

        // Do while looping until record number is entered
        do {
            System.out.println(colour[1] + "Please enter Record number you wish to delete: " + colour[5]);

            try {
                deleteReviewRecordNumber = deleteScanner.nextInt();
                deleteScanner.nextLine();
                if ((deleteReviewRecordNumber > totalReviews) || (deleteReviewRecordNumber <= 0)) {
                    System.out.println(colour[0] + deleteReviewRecordNumber + " is an incorrect entry." + colour[5]);
                    ErrorLog.logError("Line 264 - " + deleteReviewRecordNumber + " is an incorrect entry.");
                }
            } catch (InputMismatchException e) {
                System.out.println(colour[0] + "Incorrect entry." + colour[5]);
                ErrorLog.logError("Line 268 - Incorrect entry.");
                deleteScanner.nextLine();
            }
        } while ((deleteReviewRecordNumber > totalReviews) || (deleteReviewRecordNumber <= 0));
        do {
            System.out.println(colour[4] + "You have selected record # " + deleteReviewRecordNumber + colour[5]);
            System.out.println(colour[1] + "Are you sure? Y/N"+ colour[5]);
            deleteConfirm = deleteScanner.nextLine();
        } while ((!deleteConfirm.toLowerCase().equals("y")) && (!deleteConfirm.toLowerCase().equals("n")));

        if (deleteConfirm.toLowerCase().equals("y")) {
            manager.deleteReview(deleteReviewRecordNumber);
            System.out.println(colour[1] + "Record " + deleteReviewRecordNumber + " deleted" + colour[5]);
        } else if (deleteConfirm.toLowerCase().equals("n")) {
            System.out.println(colour[1] + "Delete cancelled" + colour[5]);
            return;

        }
    }

    // Save all reviews in the arrayList to a file
    private static void saveAllReviews(Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println(colour[0] + "There are no reviews to save." + colour[5]);
            ErrorLog.logError("Line 293 - There are no reviews to save.");
            return;
        }

        manager.saveToFile();
        System.out.println(colour[1] + "Reviews successfully saved!" + colour[5]);

    }

    // Load all reviews from file back into the arrayList
    private static void loadAllReviews(Manager manager) {
        manager.loadFromFile();
    }

}
