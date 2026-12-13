/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package ca.sheridancollege.group5.war.player;

import java.util.List;

import ca.sheridancollege.group5.war.model.Hand;
import ca.sheridancollege.group5.war.model.PlayingCard;

/**
 * A class that models each Player in the game. Players have an identifier, which should be unique.
 * A player holds a hand of cards and keeps a running count of wins and losses across games.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020, John Smela, 2026
 */
public abstract class Player {

    private String name; //the unique name for this player
    private Hand hand;
    private int wins;     
    private int losses;   

    /**
     * A constructor that allows you to set the player's unique ID
     *
     * @param name the unique ID to assign to this player.
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * @return the player name
     */
    public String getName() {
        return name;
    }

    /**
     * Ensure that the playerID is unique
     *
     * @param name the player name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the player's current hand.
     *
     * @return the hand, or null if no hand has been dealt yet
     */
    public Hand getHand() {
        return hand;
    }

    /**
     * Gives the player a hand, replacing any previous one. Called at the start
     * of each game when the deck is dealt.
     *
     * @param hand the hand to assign to this player
     */
    public void setHand(Hand hand) {
        this.hand = hand;
    }

    /**
     * Checks whether the player still has cards left to play.
     * The hand must be set first, or this throws a NullPointerException.
     *
     * @return true if the hand has at least one card, false if it is empty
     */
    public boolean hasCards() {
        return !hand.getCards().isEmpty();
    }

    /**
     * Counts the cards in the player's hand.
     * The hand must be set first, or this throws a NullPointerException.
     *
     * @return the number of cards currently in the hand
     */
    public int getCardCount() {
        return hand.getCards().size();
    }

    /**
     * Removes and returns the top card of the hand, or null if the hand is empty.
     * Package-private so only the subclasses in this package use it through play().
     *
     * @return the top card, or null if the hand is empty
     */
    PlayingCard playTopCard() {
        if (!hasCards()) {
            return null;
        }
        return (PlayingCard) hand.getCards().remove(0);
    }

    /**
     * Adds won cards to the bottom of the hand.
     *
     * @param wonCards the cards the player has won, for example from a round or a war
     */
    public void collectCards(List<PlayingCard> wonCards) {
        hand.getCards().addAll(wonCards);
    }

    /**
     * @return the number of games this player has won
     */
    public int getWins() {
        return wins;
    }

    /**
     * @return the number of games this player has lost
     */
    public int getLosses() {
        return losses;
    }

    /**
     * Adds one to this player's win count. Called when the player wins a game.
     */
    public void recordWin() {
        wins++;
    }

    /**
     * Adds one to this player's loss count. Called when the player loses a game.
     */
    public void recordLoss() {
        losses++;
    }

    /**
     * Plays the next card from this player's hand.
     * Subclasses define how the card is chosen.
     *
     * @return the card played, or null if the hand is empty
     */
    public abstract PlayingCard play();

}