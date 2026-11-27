
import java.util.ArrayList;
import java.util.Scanner;

import model.GameReview;

public class MyOwnProgram {

    public static void main(String[] args) {
        // Initialising variables
        int choice = 0;
        boolean continueProgram = true;
        String continueYN;
        // Loading Scanner
        Scanner scanner = new Scanner(System.in);
        // Creating arrays for program
        ArrayList<GameReview> reviewOfGames = new ArrayList<GameReview>();

        while (continueProgram) { // While Loop for Main menu
            do {
                // Main menu
                System.out.println("Welcome!  Please select from the following options: ");
                System.out.println("1. Add a review");
                System.out.println("2. View all reviews");
                System.out.println("3. Exit");
                System.out.println("Press 1, 2 or 3 and press enter");
                choice = scanner.nextInt();
                scanner.nextLine();
                if (!(choice >= 1 && choice <= 3)) {
                    System.out.println(choice + " is an incorrect entry.");

                }
            } while (!(choice >= 1 && choice <= 3));
            System.out.println("You chose " + choice);

            switch (choice) {
                case 1:
                    addReview(scanner, reviewOfGames);
                    break;

                case 2:
                    viewReviews(reviewOfGames);
                    break;

                case 3:
                    System.out.println("Thank you for using our Game Review system!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Error! incorrect choice!");
                    break;
            }
            do {
                System.out.println("do you want to continue? y/n");
                continueYN = scanner.nextLine();
            } while ((!continueYN.equals("y")) && (!continueYN.equals("n")));
            if (continueYN.toLowerCase().equals("y")) {
                continueProgram = true;
            } else if (continueYN.toLowerCase().equals("n")) {
                continueProgram = false;

            }

        }

        System.out.println("This code has now ended.  Goodbye!");

        scanner.close();
    }

    private static void addReview(Scanner reviewScanner, ArrayList<GameReview> reviewOfGames) {
        System.out.println("Welcome!  Please enter the computer game you wish to review.");
        String gameName = reviewScanner.nextLine();
        System.out.println("You are reviewing " + gameName + ". Good choice!");
        System.out.println("Tell me, what do you enjoy about " + gameName + "?");
        String positiveReview = reviewScanner.nextLine();
        System.out.println("Interesting...");
        System.out.println("If you created it, what do you think you could do to improve it?");
        String negativeReview = reviewScanner.nextLine();
        System.out.println("That's great.  Thanks.");
        System.out.println("How many Stars would you rate it on a scale of 1-10, 1 being awful, 10 being the best!");
        int gameRating = reviewScanner.nextInt();
        reviewScanner.nextLine();

        // Create object to hold reviews
        GameReview review = new GameReview(gameName, positiveReview, negativeReview, gameRating);

        // Add review to arrayList
        reviewOfGames.add(review);

        System.out.println("Perfect.");

    }

    private static void viewReviews(ArrayList<GameReview> reviewOfGames) {

        System.out.println("***********************************");
        System.out.println("******GAME REVIEW SYSTEM***********");
        System.out.println("***********************************");
        for (int i = 0; i < reviewOfGames.size(); i++) {
            GameReview review = reviewOfGames.get(i);
            System.out.println("");
            System.out.println("***********************************");
            System.out.println("Record #" + (i + 1));
            System.out.println("Game:");
            System.out.println(review.getGameName());
            System.out.println("Pros:");
            System.out.println(review.getPositiveReview());
            System.out.println("Cons:");
            System.out.println(review.getNegativeReview());
            System.out.println("Rated:");
            System.out.println(review.getGameRating() + " stars!");
            System.out.println("***********************************");
            System.out.println("");

        }

    }

}
