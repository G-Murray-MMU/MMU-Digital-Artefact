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

import logic.Manager;
import model.GameReview;

public class GameReviewProgram {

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
                System.out.println("Welcome!  Please select from the following options: ");
                System.out.println("1. Add a review");
                System.out.println("2. View all reviews");
                System.out.println("3. Search for a review");
                System.out.println("4. Delete a review");
                System.out.println("5. Save all reviews");
                System.out.println("6. Load all reviews");
                System.out.println("7. Exit");
                System.out.println("Press 1, 2, 3, 4, 5, 6 or 7 and press enter");
                try {
                    choice = scanner.nextInt();
                    scanner.nextLine();
                    if (!(choice >= 1 && choice <= 7)) {
                        System.out.println(choice + " is an incorrect entry.");
                        choice = 0;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Incorrect entry.");
                    choice = 0; // resetting choice to stop an invalid choice staying in the memory.
                    scanner.nextLine();
                }

            } while (!(choice >= 1 && choice <= 7));
            System.out.println("You chose " + choice);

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
                    System.out.println("Thank you for using our Game Review system!");
                    return;

                default:
                    System.out.println("Error! incorrect choice!");
                    break;
            }
            // do while to loop "do you want to continue"
            do {
                System.out.println("do you want to continue? y/n");
                continueYN = scanner.nextLine();
            } while ((!continueYN.toLowerCase().equals("y")) && (!continueYN.toLowerCase().equals("n")));
            if (continueYN.equals("y")) {
                continueProgram = true;
            } else {
                continueProgram = false;

            }

        }

        System.out.println("This code has now ended.  Goodbye!");

        scanner.close();
    }
    // Add review method for adding a game review.
    private static void addReview(Scanner reviewScanner, Manager manager) {
        // Add game name
        String gameName;
        do {
            System.out.println("Welcome!  Please enter the computer game you wish to review.");
            gameName = reviewScanner.nextLine();
        } while (gameName.equals(""));
        System.out.println("You are reviewing " + gameName + ". Good choice!");
        // Add positive review
        String positiveReview;
        do {
            System.out.println("Tell me, what do you enjoy about " + gameName + "?");
            positiveReview = reviewScanner.nextLine();
        } while (positiveReview.equals(""));
        System.out.println("Interesting...");
        // Add negative review
        String negativeReview;
        do {
            System.out.println("If you created it, what do you think you could do to improve it?");
            negativeReview = reviewScanner.nextLine();
        } while (negativeReview.equals(""));
        System.out.println("That's great.  Thanks.");
        // Add game rating
        String ratingInput;
        int gameRating = 0;
        do {
            System.out.println("How many Stars would you rate it on a scale of 1-10, 1 being awful, 10 being the best!");
            ratingInput = reviewScanner.nextLine();
            try {   // Try, catch to catch out invalid input outwith integer values
                gameRating = Integer.parseInt(ratingInput);
                if (!(gameRating >= 1 && gameRating <= 10)) {
                    System.out.println(gameRating + " is an incorrect entry.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Incorrect entry.");
                reviewScanner.nextLine();
            } catch (NumberFormatException e){
                System.out.println("Incorrect entry.");
            }

        } while (!(gameRating >= 1 && gameRating <= 10));
        System.out.println("You chose " + gameRating);

        // Create object to hold reviews
        GameReview review = new GameReview(gameName, positiveReview, negativeReview, gameRating);

        // Add review to arrayList
        manager.addReview(review);

        System.out.println("Perfect.");

    }

    // Views all reviews held in the arrayList
    private static void viewReviews(Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println("There are no reviews to view.");
            return;
        }

        System.out.println("------------------------------------");
        System.out.println("--------GAME REVIEW SYSTEM----------");
        System.out.println("------------------------------------");
        for (int i = 0; i < manager.getReviews().size(); i++) {
            GameReview review = manager.getReviews().get(i);
            System.out.println("");
            System.out.println("------------------------------------");
            System.out.println("------ Record #" + (i + 1) + "------");
            System.out.println("Game: " + review.getGameName());
            System.out.println("Pros: " + review.getPositiveReview());
            System.out.println("Cons: " + review.getNegativeReview());
            System.out.println("Rated: " + review.getGameRating() + " stars!");
            System.out.println("-----------------------------------");
            System.out.println("");

        }

    }

    // Searches arrayList for entered search term
    private static void searchReviews(Scanner searchScanner, Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println("There are no reviews to search.");
            return;
        }

        String searchGameString;
        do {
            System.out.println("Please enter the game name you wish to search for:");
            searchGameString = searchScanner.nextLine();
        } while (searchGameString.equals(""));
        System.out.println("Searching for " + searchGameString + "...");

        ArrayList<GameReview> reviews = manager.searchForGame(searchGameString);

        if (!reviews.isEmpty()) {
            for (GameReview review : reviews) {
                System.out.println("");
                System.out.println("------------------------------------");
                System.out.println("---- Review of: " + review.getGameName() + " ----");
                System.out.println("Pros: " + review.getPositiveReview());
                System.out.println("Cons: " + review.getNegativeReview());
                System.out.println("Rated: " + review.getGameRating());
                System.out.println("------------------------------------");
            }
        } else {
            System.out.println("Sorry, review not found");
        }

    }

    // Delete a review logic
    private static void deleteReview(Scanner deleteScanner, Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println("There are no reviews to delete");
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
            System.out.println("Please enter Record number you wish to delete: ");

            try {
                deleteReviewRecordNumber = deleteScanner.nextInt();
                deleteScanner.nextLine();
                if ((deleteReviewRecordNumber > totalReviews) || (deleteReviewRecordNumber <= 0)) {
                    System.out.println(deleteReviewRecordNumber + " is an incorrect entry.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Incorrect entry.");
                deleteScanner.nextLine();
            }
        } while ((deleteReviewRecordNumber > totalReviews) || (deleteReviewRecordNumber <= 0));
        do {
            System.out.println("You have selected record # " + deleteReviewRecordNumber);
            System.out.println("Are you sure? Y/N");
            deleteConfirm = deleteScanner.nextLine();
        } while ((!deleteConfirm.toLowerCase().equals("y")) && (!deleteConfirm.toLowerCase().equals("n")));

        if (deleteConfirm.toLowerCase().equals("y")) {
            manager.deleteReview(deleteReviewRecordNumber);
            System.out.println("Record " + deleteReviewRecordNumber + " deleted");
        } else if (deleteConfirm.toLowerCase().equals("n")) {
            System.out.println("Delete cancelled");
            return;

        }
    }

    // Save all reviews in the arrayList to a file
    private static void saveAllReviews(Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println("There are no reviews to save.");
            return;
        }

        manager.saveToFile();
        System.out.println("Reviews successfully saved!");

    }

    // Load all reviews from file back into the arrayList
    private static void loadAllReviews(Manager manager) {
        manager.loadFromFile();
    }

}
