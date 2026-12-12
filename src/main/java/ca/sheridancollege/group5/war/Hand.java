package ca.sheridancollege.group5.war;

/**
 * A hand of playing cards.
 * The hand contains a collection of cards pulled from the deck.
 * Both hands recieve 26 cards.
 * 
 * @author Rylan Baker
 */
public class Hand extends GroupOfCards {
    public final int HAND_SIZE = 26;

    public Hand() {
        super(26);
    }

    public void addCardToHand(PlayingCard card) {
        this.cards.add(card);
    }
    
    public PlayingCard flipTopCard() {
        // returns null if hand is empty
        if (cards.isEmpty()) {
            return null;
        }

        // returns the top card and removes it from the hand
        return (PlayingCard) cards.remove(0);
    }
    
}
