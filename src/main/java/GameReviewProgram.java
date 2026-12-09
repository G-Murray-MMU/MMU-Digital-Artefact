
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import logic.Manager;
import model.GameReview;

public class GameReviewProgram {

    public static void main(String[] args) {
        // Initialising variables
        int choice = 0;
        boolean continueProgram = true;
        String continueYN;
        // Loading Scanner
        Scanner scanner = new Scanner(System.in);
        // Creating arrays for program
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
                    }
                } catch (InputMismatchException e) {
                    System.out.println(choice + " is an incorrect entry.");
                    choice = 0;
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
            do {
                System.out.println("do you want to continue? y/n");
                continueYN = scanner.nextLine();
            } while ((!continueYN.toLowerCase().equals("y")) && (!continueYN.toLowerCase().equals("n")));
            if (continueYN.equals("y")) {
                continueProgram = true;
            } else if (continueYN.equals("n")) {
                continueProgram = false;

            }

        }

        System.out.println("This code has now ended.  Goodbye!");

        scanner.close();
    }

    private static void addReview(Scanner reviewScanner, Manager manager) {
        String gameName;
        do {
            System.out.println("Welcome!  Please enter the computer game you wish to review.");
            gameName = reviewScanner.nextLine();
        } while (gameName.equals(""));
        System.out.println("You are reviewing " + gameName + ". Good choice!");
        String positiveReview;
        do {
            System.out.println("Tell me, what do you enjoy about " + gameName + "?");
            positiveReview = reviewScanner.nextLine();
        } while (positiveReview.equals(""));
        System.out.println("Interesting...");
        String negativeReview;
        do {
            System.out.println("If you created it, what do you think you could do to improve it?");
            negativeReview = reviewScanner.nextLine();
        } while (negativeReview.equals(""));
        System.out.println("That's great.  Thanks.");
        int gameRating = 0;
        do {
            System.out.println("How many Stars would you rate it on a scale of 1-10, 1 being awful, 10 being the best!");
            try {
                gameRating = reviewScanner.nextInt();
                reviewScanner.nextLine();
                if (!(gameRating >= 1 && gameRating <= 10)) {
                    System.out.println(gameRating + " is an incorrect entry.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Incorrect entry.");
                reviewScanner.nextLine();
            }

        } while (!(gameRating >= 1 && gameRating <= 10));
        System.out.println("You chose " + gameRating);

        // Create object to hold reviews
        GameReview review = new GameReview(gameName, positiveReview, negativeReview, gameRating);

        // Add review to arrayList
        manager.addReview(review);

        System.out.println("Perfect.");

    }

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

    private static void deleteReview(Scanner deleteScanner, Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println("There are no reviews to delete");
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
        int deleteReviewRecordNumber = 0;
        int totalReviews = manager.getReviews().size();
        String deleteConfirm;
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

    private static void saveAllReviews(Manager manager) {

        if (manager.getReviews().isEmpty()) {
            System.out.println("There are no reviews to save.");
            return;
        }

        manager.saveToFile();
        System.out.println("Reviews successfully saved!");

    }

    private static void loadAllReviews(Manager manager) {
        manager.loadFromFile();
    }

}
