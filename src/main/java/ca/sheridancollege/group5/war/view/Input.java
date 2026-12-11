package ca.sheridancollege.group5.war.view;

import java.util.Scanner;

public class Input {

    static Scanner s = new Scanner(System.in);

    public static String getUserInput(String prompt) {
        System.out.println(prompt);
        String userInput = s.nextLine();
        
        return userInput;
    }

    public static void closeScanner() {
        s.close();
    }
}
