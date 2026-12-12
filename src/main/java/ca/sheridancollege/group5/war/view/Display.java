package ca.sheridancollege.group5.war.view;

import ca.sheridancollege.group5.war.model.Card;
import ca.sheridancollege.group5.war.model.GroupOfCards;
import ca.sheridancollege.group5.war.model.PlayingCard;
import ca.sheridancollege.group5.war.player.Player;

public class Display {

    public static void displayGroupOfCards(GroupOfCards cards) {
        for (Card card : cards.getCards()) {
            displayPlayingCard((PlayingCard) card);
        }
    }

    public static void displayPlayingCard(PlayingCard card) {
        String suitRank = "";
        String suitSymbol = "";

        switch (card.getSuit()) {
            case CLUBS:
                suitSymbol = "♣";
                break;
            case DIAMONDS:
                suitSymbol = "♦";
                break;
            case HEARTS:
                suitSymbol = "♥";
                break;
            case SPADES:
                suitSymbol = "♠";
                break;
        }

        switch (card.getRank()) {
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
                suitRank = String.valueOf(card.getRank().getValue());
        }

        System.out.println(suitRank + suitSymbol);
    }

    public static void displayHandSize(Player player) {
        System.out.println(player.getName() + " hand size: " + player.getCardCount());
    }

    public static void displayWinner(Player player) {
        System.out.println("Winner: " + player.getName());
    }

    public static void displayRecord(Player player) {
        System.out.println(player.getName() + " - Wins: " + player.getWins()
                + ", Losses: " + player.getLosses());
    }
}
