/*
 Game Review stores each individual game review.
This class stores the game name, positive review, 
negative review and game rating.
*/

package model;

public class GameReview {

    // Declaring private variables
    private String _gameName;
    private String _positiveReview;
    private String _negativeReview;
    private int _gameRating;


    // Creates the constructors to store the game name, positive review, negative review and game rating.
        public GameReview(String gameName, String positiveReview, String negativeReview, int gameRating) {
        this._gameName = gameName;
        this._positiveReview = positiveReview;
        this._negativeReview = negativeReview;
        this._gameRating = gameRating;
    }

    // Getters - Returns the values in the object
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

    // Setters - to set and update the values in the object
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
