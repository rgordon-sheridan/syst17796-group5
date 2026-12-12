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
        boolean playAgain;

        // Run main game loop
        do {
            WarGame game = new WarGame();
            game.setPlayers(players);
            game.play();

            // Prompt user to play again
            if (Input.getUserInput("Do you want to play again (yes/no): ").equalsIgnoreCase("yes")) {
                playAgain = true;
            } else {
                playAgain = false;
            }
        } while (playAgain);

        Input.closeScanner();
    }
}
