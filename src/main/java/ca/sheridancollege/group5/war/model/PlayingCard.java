package ca.sheridancollege.group5.war.model;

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

    public Suit getSuit() {
        return this.suit;
    }

    public Rank getRank() {
        return this.rank;
    }

    @Override
    public String toString() {
        return String.format("%s of %s", this.rank, this.suit);
    }
    
}
