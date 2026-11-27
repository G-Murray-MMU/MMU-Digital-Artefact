package logic;

import java.util.ArrayList;

import model.GameReview;

public class Manager {

    private ArrayList<GameReview> _reviewOfGames;

    //constructors
    public Manager() {
        this._reviewOfGames = new ArrayList<GameReview>();
    }

    public void addGames(GameReview review){
                _reviewOfGames.add(review);
    }

}
