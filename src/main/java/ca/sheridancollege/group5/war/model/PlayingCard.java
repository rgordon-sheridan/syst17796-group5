package ca.sheridancollege.group5.war.model;

/**
 * A class to be used as the base Card class for the project. Must be general enough to be instantiated for any Card
 * 
 *
 * @author Ryan Gordon
 */
public class PlayingCard extends Card {

    public enum Suit { CLUBS, DIAMONDS, HEARTS, SPADES }
    public enum Rank { 
        TWO(2), THREE(3), FOUR(4), FIVE(5), 
        SIX(6), SEVEN(7), EIGHT(8), NINE(9), 
        TEN(10), JACK(11), QUEEN(12), KING(13), ACE(14);

        private final int value;
        private Rank(int value) { this.value = value; }
        public int getValue() { return value; }
    }

    private final Suit suit;
    private final Rank rank;

    public PlayingCard(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    /**
     * @return the suit.
     */
    public Suit getSuit() {
        return this.suit;
    }

    /**
     * @return the rank.
     */
    public Rank getRank() {
        return this.rank;
    }

    /**
     * @return String representation of the suit and rank of a card.
     */    
    @Override
    public String toString() {
        String suitRank = "";
        String suitSymbol = "";

        switch (this.getSuit()) {
            case CLUBS:
                // suitSymbol = "♣";
                suitSymbol = "Clubs";
                break;
            case DIAMONDS:
                // suitSymbol = "♦";
                suitSymbol = "Diamonds";
                break;
            case HEARTS:
                // suitSymbol = "♥";
                suitSymbol = "Hearts";
                break;
            case SPADES:
                // suitSymbol = "♠";
                suitSymbol = "Spades";
                break;
        }

        switch (this.getRank()) {
            case JACK:
                suitRank = "J";
                break;
            case QUEEN:
                suitRank = "Q";
                break;
            case KING:
                suitRank = "K";
                break;
            case ACE:
                suitRank = "A";
                break;
            default:
                // Transform value of card from int to String
                suitRank = String.valueOf(this.getRank().getValue());
        }

        return (suitRank + " of " + suitSymbol);
    }
    
}
