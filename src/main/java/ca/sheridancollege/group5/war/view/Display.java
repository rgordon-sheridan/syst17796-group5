package ca.sheridancollege.group5.war.view;

import ca.sheridancollege.group5.war.PlayingCard;
import ca.sheridancollege.group5.war.Card;
import ca.sheridancollege.group5.war.GroupOfCards;
import ca.sheridancollege.group5.war.Player;

public class Display {

    public static void displayGroupOfCards(GroupOfCards cards) {
        for (Card card : cards.getCards()) {
            displayPlayingCard((PlayingCard) card);
        }
    }

    public static void displayPlayingCard(PlayingCard card) {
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

        System.out.println(card.getRank() + suitSymbol);
    }

    public static void displayWinner(Player player) {
        System.out.println("Winner: " + player.getName());
    }
}
