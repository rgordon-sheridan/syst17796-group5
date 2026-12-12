package ca.sheridancollege.group5.war.model;

/**
 * A deck of playing cards.
 * The deck is a singleton instance that should be instantiated with the buildDeck() method
 * 
 * @author Ryan Gordon
 */
public class Deck extends GroupOfCards {

    public static final int DECK_SIZE = 52;

    private static Deck instance;

    private Deck() {
        super(DECK_SIZE);

        for (PlayingCard.Suit suit : PlayingCard.Suit.values()) {
            for (PlayingCard.Rank rank : PlayingCard.Rank.values()) {
                addCardToDeck(new PlayingCard(suit, rank));
            }
        }

        this.shuffle();
    }

    /**
     * Create the singleton deck instance
     * @return The singleton instance
     */
    public static Deck buildDeck() {
        //Comment the if statement out but not the instance and the for loop in main works
        if (instance == null) {
            instance = new Deck();
        }
        return instance;
    }

    private void addCardToDeck(PlayingCard card) {
        this.cards.add(card);
    }
}
