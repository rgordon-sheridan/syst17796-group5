package ca.sheridancollege.group5.war.model;

/**
 * A hand of playing cards.
 * The hand contains a collection of cards pulled from the deck.
 * Both hands recieve 26 cards.
 * 
 * @author Rylan Baker
 * @author Ryan Gordon
 */
public class Hand extends GroupOfCards {
    public static final int HAND_SIZE = Deck.DECK_SIZE / 2;

    public Hand() {
        super(HAND_SIZE);
    }

    /**
     * @param card the specific card being added ot the hand
     */
    public void addCardToHand(PlayingCard card) {
        this.cards.add(card);
    }
    
    /**
     * Gets the top card from the players hand and removes it
     * 
     * @return top hand in the player's hand.
     */ 
    public PlayingCard flipTopCard() {
        // returns null if hand is empty
        if (cards.isEmpty()) {
            return null;
        }

        // returns the top card and removes it from the hand
        return (PlayingCard) cards.remove(0);
    }
    
}
