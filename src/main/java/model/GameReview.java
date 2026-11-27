package model;

public class GameReview {

    // Declaring private variables
    private String _gameName;
    private String _positiveReview;
    private String _negativeReview;
    private int _gameRating;

    public GameReview(String gameName, String positiveReview, String negativeReview, int gameRating) {

        // Adding constructors
        this._gameName = gameName;
        this._positiveReview = positiveReview;
        this._negativeReview = negativeReview;
        this._gameRating = gameRating;
    }

    // Adding getters
    public String getGameName() {
        return _gameName;
    }

    public String getPositiveReview() {
        return _positiveReview;
    }

    public String getNegativeReview() {
        return _negativeReview;
    }

    public int getGameRating() {
        return _gameRating;
    }

    // Adding setters
    public void setGameName(String gameName) {
        this._gameName = gameName;
    }

    public void setPositiveReview(String positiveReview) {
        this._positiveReview = positiveReview;
    }

    public void setNegativeReview(String negativeReview) {
        this._negativeReview = negativeReview;
    }

    public void setGameRating(int gameRating) {
        this._gameRating = gameRating;
    }

}
