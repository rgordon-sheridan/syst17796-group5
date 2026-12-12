package ca.sheridancollege.group5.war;

import ca.sheridancollege.group5.war.view.Display;
import ca.sheridancollege.group5.war.view.Input;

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

            // ask if player wants to flip next card or exit game
            if (Input.getUserInput("Would you like to flip your card or exit (exit/flip): ").equalsIgnoreCase("flip")) {

                // Flip top cards
                PlayingCard playerCard = playerHand1.flipTopCard();
                PlayingCard computerCard = playerHand2.flipTopCard();

                // Display flipped cards
                System.out.println("Player flipped:");
                System.out.println(playerCard);

                System.out.println("Computer has");
                System.out.println(computerCard);

                // determine which card won or if we need to start a "war"
                if (playerCard.getRank().getValue() > computerCard.getRank().getValue()) {

                    System.out.println("Player 1 wins code goes here");

                    // add all cards that are currently in play to winner's hand
                    playerHand1.addCardToHand(playerCard);
                    playerHand1.addCardToHand(computerCard);

                }
                else if (computerCard.getRank().getValue() > playerCard.getRank().getValue()) {

                    System.out.println("Computer wins code goes here");

                    // add all cards that are currently in play to winner's hand
                    playerHand2.addCardToHand(playerCard);
                    playerHand2.addCardToHand(computerCard);

                }
                else {

                    System.out.println("Go to war!");

                    // add war logic here

                }

            }
            else {
                //End game
                this.gameRunning = false;
            }

            // check if either player's hand is empty, if so declare other player as winner of the game
            if (playerHand1.getCards().isEmpty()) {
                this.winner = getPlayers().get(1); // player 2 wins if player 1's deck is empty
            }
            else if (playerHand2.getCards().isEmpty()) {
                this.winner = getPlayers().get(0); // player 1 wins if player 2's deck is empty
            }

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
