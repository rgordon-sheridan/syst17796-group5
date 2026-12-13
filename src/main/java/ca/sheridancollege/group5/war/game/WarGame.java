package ca.sheridancollege.group5.war.game;

import java.util.ArrayList;
import java.util.Collections;

import ca.sheridancollege.group5.war.model.Deck;
import ca.sheridancollege.group5.war.model.Hand;
import ca.sheridancollege.group5.war.model.PlayingCard;
import ca.sheridancollege.group5.war.player.Player;
import ca.sheridancollege.group5.war.view.Display;
import ca.sheridancollege.group5.war.view.Input;

/**
 * Handles the main game loop of the game War
 * 
 * @author Ryan Gordon
 */
public class WarGame extends Game {

    private Deck deck;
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

        Player player1;
        Player player2;

        try {
            player1 = this.getPlayers().get(0);
            player2 = this.getPlayers().get(1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Players not found.");
            return;
        }

        // deal out deck to players
        Hand playerHand1 = new Hand();
        Hand playerHand2 = new Hand();
        this.splitDeck(this.deck, playerHand1, playerHand2);
        player1.setHand(playerHand1);
        player2.setHand(playerHand2);

        displayPlayerHandSizes();

        // Start game loop
        this.gameRunning = true;
        while (gameRunning) {
            // ask if player wants to flip next card or exit game
            if (!Input.getUserInput("\nPress 'Enter' to continue, type 'exit' to end game: ").equalsIgnoreCase("exit")) {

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
                }
                else if (computerCard.getRank().getValue() > playerCard.getRank().getValue()) {

                    System.out.println(String.format("%s wins!", player2.getName())); 
                    awardPile(playerHand2);
                }
                else {
                    System.out.println("Go to war!");
                    handleWar(playerHand1, playerHand2);

                }

                // Display hand size of all players at the end of each loop
                displayPlayerHandSizes();
            } else {
                //End game
                System.out.println("Game ended");
                this.gameRunning = false;
                return;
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

    // for loop which runs 52 times (number of cards in the deck) and assigns a hand the top card
    private void splitDeck(Deck deck, Hand hand1, Hand hand2) {
        deck.shuffle();
        for (int i = 0; i < Deck.DECK_SIZE; i++) {
            PlayingCard card = (PlayingCard) deck.getCards().get(i); // gets first card in the deck's index, removes it, and adds it to the hand

            // if i is even, add to playerHand1, if i is odd, add to playerHand2
            if (i % 2 == 0) {
                hand1.addCardToHand(card);
            }
            else {
                hand2.addCardToHand(card);
            }

        }
    }

    private void displayPlayerHandSizes() {
        for (Player p : this.getPlayers()) {
            Display.displayHandSize(p);
        }
    }

    private void awardPile(Hand winnerHand) {
        if (winnerHand != null) {
            Collections.shuffle(pile); // shuffle the pile before awarding it to the winner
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
