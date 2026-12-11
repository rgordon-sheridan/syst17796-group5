package ca.sheridancollege.group5.war.view;

import ca.sheridancollege.group5.war.Card;
import ca.sheridancollege.group5.war.GroupOfCards;

public class TerminalDisplay implements Display {

    @Override
    public void displayGroupOfCards(GroupOfCards cards) {
        for (Card card : cards.getCards()) {
            displayCard(card);
        }
    }

    @Override
    public void displayCard(Card card) {
        System.out.println(card);
    }

}
