package ca.sheridancollege.group5.war;

import ca.sheridancollege.group5.war.view.Display;

public class WarGame extends Game {

    private GroupOfCards deck;
    private Player winner;
    private boolean gameRunning = false;

    public WarGame() {
        super("War");
        this.deck = Deck.buildDeck();
    }

    @Override
    public void play() {
        // Make winner null incase this is not the first time play() is being called
        this.winner = null;

        //initial setup
            // deal deck out to player's hands

        // Start game loop
        this.gameRunning = true;
        while (gameRunning) {
            // ask if player wants tot flip next card or exit game

            // determine which card won or if we need to start a "war"

            // add all cards that are currently in play to winner's hand

            // check if either player's hand is empty, if so declare other player as winner of the game
            // Stop game loop from running again if a winner has been assigned
            if (this.winner != null) {
                gameRunning = false;
            }
        }
    }

    @Override
    public void declareWinner() {
        Display.displayWinner(this.winner);
    }  
}
