package gamescabinet;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class mainmenu {
    public static void main(String[] args) {
        boolean gameOpen = true;

        whlie (gameOpen) {
            printGameMenu();

            Scanner input = new Scanner(System.in);
            String gamePicked = input.nextLine();

            switch(gamePicked) {
                case "G1":
                case "1":
                    System.out.println("Playing Tic-Tac-Toe");
                    break;

                default:
                    System.out.println("Invalid input. Please enter one of the options provided at the start of the name of the game to choose it to play.");
            }
        }


    }

    public static void printGameMenu() {
        System.out.println("""
                Which game did you want to play?
                
                (G1/1) Tic-Tac-Toe
                """);
    }

    public static int processGameChoice(String choice) {
        Pattern pattern = Pattern.compile("G\\d");
        boolean validString = Pattern.matches("G\\d", choice);

        if (Pattern.matches("G\\d+", choice)) {
            String.valueOf(choice, 1, choice.length());
        }else if (Pattern.matches("\\d+", choice)) {

        }

        return -1;
    }
}
