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
    
    public int filpTopCard() {
       return this.cards.get(0).getRank().getValue();
    }
    
}
