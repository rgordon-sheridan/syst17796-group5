package ca.sheridancollege.group5.war.game;

import java.util.ArrayList;

import ca.sheridancollege.group5.war.model.Deck;
import ca.sheridancollege.group5.war.model.GroupOfCards;
import ca.sheridancollege.group5.war.model.Hand;
import ca.sheridancollege.group5.war.model.PlayingCard;
import ca.sheridancollege.group5.war.player.Player;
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

        Player player1 = this.getPlayers().get(0);
        Player player2 = this.getPlayers().get(1);

        // create player hands
        Hand playerHand1 = new Hand();
        Hand playerHand2 = new Hand();

        // for loop which runs 52 times (number of cards in the deck) and assigns a hand the top card
        for (int i = 0; i < Deck.DECK_SIZE; i++) {
            PlayingCard card = (PlayingCard) deck.getCards().get(i); // gets first card in the deck's index, removes it, and adds it to the hand

            // if i is even, add to playerHand1, if i is odd, add to playerHand2
            if (i % 2 == 0) {
                playerHand1.addCardToHand(card);
            }
            else {
                playerHand2.addCardToHand(card);
            }
            //Added this so the deck is random when replaying
            deck.shuffle();

        }

        player1.setHand(playerHand1);
        player2.setHand(playerHand2);

        // check the size of both hands (will comment out later)
        for (Player p : this.getPlayers()) {
            Display.displayHandSize(p);
        }

        // Start game loop
        this.gameRunning = true;
        while (gameRunning) {

            // ask if player wants to flip next card or exit game
            if (Input.getUserInput("\nWould you like to flip your card or exit (exit/flip): ").equalsIgnoreCase("flip")) {

                // Flip top cards
                PlayingCard playerCard = playerHand1.flipTopCard();
                PlayingCard computerCard = playerHand2.flipTopCard();

                //add all cards currently in play to pile
                pile.add(playerCard);
                pile.add(computerCard);

                // Display flipped cards
                System.out.print(String.format("%s flipped: %s    ", player1.getName(), playerCard));
                System.out.println(String.format("%s flipped: %s\n", player2.getName(), computerCard));

                // determine which card won or if we need to start a "war"
                if (playerCard.getRank().getValue() > computerCard.getRank().getValue()) {

                    System.out.println(String.format("%s wins!", player1.getName()));   
                    awardPile(playerHand1);
                    for (Player p : this.getPlayers()) {
                        Display.displayHandSize(p);
                    }

                }
                else if (computerCard.getRank().getValue() > playerCard.getRank().getValue()) {

                    System.out.println(String.format("%s wins!", player2.getName())); 
                    awardPile(playerHand2);
                    for (Player p : this.getPlayers()) {
                        Display.displayHandSize(p);
                    }

                }
                else {
                    System.out.println("Go to war!");
                    handleWar(playerHand1, playerHand2);

                }

            }
            else {
                //End game
                this.gameRunning = false;
            }

            // check if either player's hand is empty, if so declare other player as winner of the game
            if (playerHand1.getCards().isEmpty()) {
                this.winner = player2; // player 2 wins if player 1's deck is empty
                player2.recordWin();
                player1.recordLoss();
            }
            else if (playerHand2.getCards().isEmpty()) {
                this.winner = player1; // player 1 wins if player 2's deck is empty
                player1.recordWin();
                player2.recordLoss();
            }

            // Stop game loop from running again if a winner has been assigned
            if (this.winner != null) {
                gameRunning = false;
                Display.displayRecord(player1);
                Display.displayRecord(player2);
            }
        }

    }

    private void awardPile(Hand winnerHand) {
        if (winnerHand != null) {
            for (PlayingCard card : pile) {
                winnerHand.addCardToHand(card);
//                System.out.println("pile size is " + pile.size());
            }
        }
        pile.clear();
    }

    //Method to handle war outcome, orginally made it a method so it can be called from within itself in case of 2 wars
    //Still violates dry but about to fix it
    public void handleWar(Hand playerHand1, Hand playerHand2) {
        //This was used to test war
//      playerHand1.getCards().clear();

        pile.add(playerHand1.flipTopCard());
        pile.add(playerHand2.flipTopCard());
        pile.add(playerHand1.flipTopCard());
        pile.add(playerHand2.flipTopCard());
        //For reference index 0,2,4... are cards from the player's hand
        //For reference index 1,3,5... are cards from the computer's hand
        //This will skip the face down card than select the face up card
        PlayingCard playerCard = pile.get(pile.size() - 2);
        PlayingCard computerCard = pile.get(pile.size() - 1);
        if (!playerHand1.getCards().isEmpty() && !playerHand2.getCards().isEmpty()) {
            if (playerCard.getRank().getValue() > computerCard.getRank().getValue()) {
                awardPile(playerHand1);
                System.out.println("Player won the war");
            }
            else if (computerCard.getRank().getValue() > playerCard.getRank().getValue()) {
                awardPile(playerHand2);
                System.out.println("Computer won the war");
            }
            else {
                handleWar(playerHand1, playerHand2);
            }

            //These should probably be commented out for the final product
            System.out.println(playerHand1.getCards().size());
            System.out.println(playerHand2.getCards().size());
        }
        else {
            System.out.println("A player had no cards");
            awardPile(null);
        }
    }

    @Override
    public void declareWinner() {
        Display.displayWinner(this.winner);
    }
}
