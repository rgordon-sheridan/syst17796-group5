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

            // create player hands
            Hand playerHand1 = new Hand();
            Hand playerHand2 = new Hand();

            // for loop which runs 52 times (number of cards in the deck) and assigns a hand the top card
            for (int i = 0; i < 52; i++) {
                PlayingCard card = (PlayingCard) deck.getCards().remove(0); // gets first card in the deck's index, removes it, and adds it to the hand

                // if i is even, add to playerHand1, if i is odd, add to playerHand2
                if (i % 2 == 0) {
                    playerHand1.addCardToHand(card);
                } else {
                    playerHand2.addCardToHand(card);
                }

            }

            // check the size of both hands (will comment out later)
            System.out.println(playerHand1.getCards().size()); 
            System.out.println(playerHand2.getCards().size()); 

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
