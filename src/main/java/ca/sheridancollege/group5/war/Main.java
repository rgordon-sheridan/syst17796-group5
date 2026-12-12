package ca.sheridancollege.group5.war;
import java.util.ArrayList;

import ca.sheridancollege.group5.war.game.WarGame;
import ca.sheridancollege.group5.war.player.ComputerPlayer;
import ca.sheridancollege.group5.war.player.HumanPlayer;
import ca.sheridancollege.group5.war.player.Player;
import ca.sheridancollege.group5.war.view.Input;

public class Main {
    public static void main(String[] args) {

        // Create players
        Player player = new HumanPlayer(Input.getUserInput("Enter your name: "));
        Player computerPlayer = new ComputerPlayer();
        ArrayList<Player> players = new ArrayList<>();
        players.add(player);
        players.add(computerPlayer);

        // Ask user if they want to start game or exit

        // Create and setup game
        WarGame game = new WarGame();
        game.setPlayers(players);
        game.play();

        // Ask user if they want to play again
        
        //This loop can work to start another however buildDeck has to be slighty altered, there is a explaination there.
        
        String playAgain;
        do {
            game = new WarGame();
            game.setPlayers(players);
            game.play();

            playAgain = Input.getUserInput("Do you want to play again (yes/no)");
            players.clear();
        } while (playAgain.equalsIgnoreCase("yes"));
    }
}
