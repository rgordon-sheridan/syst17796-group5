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
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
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

    public Hand getHand() {
        return hand;
    }

    public void setHand(Hand hand) {
        this.hand = hand;
    }

    public boolean hasCards() {
        return !hand.getCards().isEmpty();
    }

    public int getCardCount() {
        return hand.getCards().size();
    }

    /**
     * Removes and returns the top card of the hand, or null if the hand is empty.
     */
    PlayingCard playTopCard() {
        if (!hasCards()) {
            return null;
        }
        return (PlayingCard) hand.getCards().remove(0);
    }

    /**
     * Adds won cards to the bottom of the hand.
     */
    public void collectCards(List<PlayingCard> wonCards) {
        hand.getCards().addAll(wonCards);
    }

     public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public void recordWin() {
        wins++;
    }

    public void recordLoss() {
        losses++;
    }

    /**
     * Plays the next card from this player's hand.
     */
    public abstract PlayingCard play();

}