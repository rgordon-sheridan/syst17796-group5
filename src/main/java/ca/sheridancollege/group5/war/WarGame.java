package ca.sheridancollege.group5.war;

import java.util.ArrayList;

import ca.sheridancollege.group5.war.view.Display;
import ca.sheridancollege.group5.war.view.Input;

public class WarGame extends Game {

    private GroupOfCards deck;
    private Player winner;
    private boolean gameRunning = false;
    private ArrayList<PlayingCard> pile = new ArrayList<>(); // shared pile of cards that are in play during a war, will be added to the winner's hand at the end of the war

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
                    pile.add(playerCard);
                    pile.add(computerCard);
                    awardPile(playerHand1);
                    System.out.println(playerHand1.getCards().size());
                    System.out.println(playerHand2.getCards().size());

                } else if (computerCard.getRank().getValue() > playerCard.getRank().getValue()) {

                    System.out.println("Computer wins code goes here");

                    // add all cards that are currently in play to winner's hand
                    pile.add(playerCard);
                    pile.add(computerCard);
                    awardPile(playerHand2);
                    System.out.println(playerHand1.getCards().size());
                    System.out.println(playerHand2.getCards().size());

                } else {
                    System.out.println("Go to war!");
                    handleWar(playerHand1, playerHand2, playerCard, computerCard);

                }

            } else {
                //End game
                this.gameRunning = false;
            }

            // check if either player's hand is empty, if so declare other player as winner of the game
               if (playerHand1.getCards().isEmpty()) {
                this.winner = getPlayers().get(1); // player 2 wins if player 1's deck is empty
                getPlayers().get(1).recordWin();
                getPlayers().get(0).recordLoss();
            } else if (playerHand2.getCards().isEmpty()) {
                this.winner = getPlayers().get(0); // player 1 wins if player 2's deck is empty
                getPlayers().get(0).recordWin();
                getPlayers().get(1).recordLoss();
            }

            // Stop game loop from running again if a winner has been assigned
            if (this.winner != null) {
                gameRunning = false;
                Display.displayRecord(getPlayers().get(0));
                Display.displayRecord(getPlayers().get(1));
            }
        }      
    } 

    private void awardPile(Hand winnerHand) {
        for (PlayingCard card : pile) {
            winnerHand.addCardToHand(card);
        }
        pile.clear();
    }


    //Method to handle war outcome, orginally made it a method so it can be called from within itself in case of 2 wars
    //This currently violates DRY, since it is repeating code from above. Will fix it tomorrow.
    public void handleWar(Hand playerHand1, Hand playerHand2, PlayingCard playerCard, PlayingCard computerCard) {
        //List to hold all 6 cards, 3 from computer, 3 from player
        ArrayList<PlayingCard> warCards = new ArrayList<>();
        warCards.add(computerCard);
        warCards.add(playerCard);
        warCards.add(playerHand1.flipTopCard());
        warCards.add(playerHand2.flipTopCard());
        warCards.add(playerHand1.flipTopCard());
        warCards.add(playerHand2.flipTopCard());
        //For reference index 0,2,4 are cards from the player's hand
        //For reference index 1,3,5 are cards from the computer's hand
        if (warCards.get(2).getRank().getValue() > warCards.get(3).getRank().getValue()) {
            for (int i=0; i<warCards.size(); i++){
                
                playerHand1.addCardToHand(warCards.get(i));
            }
            System.out.println("Player won the war");
        } 
        else if (warCards.get(3).getRank().getValue() > warCards.get(2).getRank().getValue()) {
            for (int i=0; i<warCards.size(); i++){
                
                playerHand2.addCardToHand(warCards.get(i));
            }
            System.out.println("Computer won the war");
        } 
        else {
            if (warCards.get(4).getRank().getValue() > warCards.get(5).getRank().getValue()) {
                for (int i=0; i<warCards.size(); i++){
                playerHand1.addCardToHand(warCards.get(i));
            }
            System.out.println("Player won the war");
            } 
            else if (warCards.get(5).getRank().getValue() > warCards.get(4).getRank().getValue()) {
                for (int i=0; i<warCards.size(); i++){
                playerHand2.addCardToHand(warCards.get(i));
            }
            System.out.println("Computer won the war");
            } else {
                handleWar(playerHand1, playerHand2, playerCard, computerCard);
            }
        }
        //These should probably be commented out for the final product
        System.out.println(playerHand1.getCards().size());
        System.out.println(playerHand2.getCards().size());
    }

    @Override
    public void declareWinner() {
        Display.displayWinner(this.winner);
    }
}
