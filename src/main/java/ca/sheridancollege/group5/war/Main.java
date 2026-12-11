package ca.sheridancollege.group5.war;
import java.util.ArrayList;
import java.util.InputMismatchException;

import ca.sheridancollege.group5.war.view.Display;
import ca.sheridancollege.group5.war.view.Input;

public class Main {
    public static void main(String[] args) {

        // Create players
        HumanPlayer player = new HumanPlayer(Input.getUserInput("Enter your name: "));
        ComputerPlayer computerPlayer = new ComputerPlayer();
        ArrayList<Player> players = new ArrayList<>();
        players.add(player);
        players.add(computerPlayer);
        // Ask user if they want to start game or exit

        // Create and setup game
        WarGame game = new WarGame();
        game.setPlayers(players);

        // Ask user if they want to play again
        
        //Should be as simple as this but I could be misunderstanding something
        String playAgain = "";
        do {          
//            WarGame game = new WarGame();
//            game.setPlayers(players);
            Input.getUserInput("Do you want to play again (yes/no)" + playAgain);
        } while (playAgain.equals("yes"));
        
    }
}
