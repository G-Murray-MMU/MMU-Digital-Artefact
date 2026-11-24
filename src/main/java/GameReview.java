
public class GameReview {

    // Declaring private variables
    private String gameName;
    private String positiveReview;
    private String negativeReview;
    private int gameRating;

    public GameReview(String gameName, String positiveReview, String negativeReview, int gameRating) {

        // Adding constructors
        this.gameName = gameName;
        this.positiveReview = positiveReview;
        this.negativeReview = negativeReview;
        this.gameRating = gameRating;
    }

    // Adding getters
    public String getGameName() {
        return gameName;
    }

    public String getPositiveReview() {
        return positiveReview;
    }

    public String getNegativeReview() {
        return negativeReview;
    }

    public int getGameRating() {
        return gameRating;
    }

    // Adding setters
    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public void setPositiveReview(String positiveReview) {
        this.positiveReview = positiveReview;
    }

    public void setNegativeReview(String negativeReview) {
        this.negativeReview = negativeReview;
    }

    public void setGameRating(int gameRating) {
        this.gameRating = gameRating;
    }

}
