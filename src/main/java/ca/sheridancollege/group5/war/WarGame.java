package ca.sheridancollege.group5.war;

import ca.sheridancollege.group5.war.view.Display;

public class WarGame extends Game {

    public Deck deck;
    public Player winner;

    public WarGame() {
        super("War");
        this.deck = Deck.buildDeck();
    }

    @Override
    public void play() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'play'");
    }

    @Override
    public void declareWinner() {
        Display.displayWinner(this.winner);
    }
    
}
