package guessinggame;

import java.io.Console;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {

        Player playerA = createPlayer("A");
        Player playerB = createPlayer("B");

        Scanner input = new Scanner(System.in);
        System.out.println("How many rounds do you want to play? ");
        while (!input.hasNextInt()) {
            System.out.println("Input is not a valid number.\n How many rounds do you want to play? ");
        }
        int rounds = input.nextInt();

        for(int i = 0; i < rounds; ++i) {
            System.out.println("\n Round " + (i + 1) + "\n");
            int target = chooseNumber(playerA);
            playerB.guess = makeGuess(playerB.name, playerA.name);

            playGame(playerB, target, playerA);

            target = chooseNumber(playerB);
            playerA.guess = makeGuess(playerA.name, playerB.name);

            playGame(playerA, target, playerB);
        }

        System.out.println("Final Scores:\n" + playerA.name +"[" + playerA.score +"]\n" + playerB.name + "[" + playerB.score + "]" );

    }

    public static Player createPlayer (String letter) {
        Scanner input = new Scanner(System.in);

        System.out.println("Player " + letter + ", please enter your name: ");

        Player p = new Player();

        p.name = input.nextLine();

        return p;
    }

    public static int chooseNumber (Player p) {
        Scanner input = new Scanner(System.in);
        System.out.println(p.name + ", please choose a number in between 1 - 50: ");
        while (!input.hasNextInt()){
            System.out.println("Input is not a valid number.\n" + p.name + ", please choose a number in between 1 - 50: ");
            input.next();
        }

        int target = input.nextInt();

        while (target > 50 || target < 1) {
            System.out.println("Input is outside of the range 1-50\n" + p.name + ", please choose a number in between 1 - 50: ");

            target = input.nextInt();
        }

        System.out.println("\n".repeat(40));

        return target;
    }

    public static int makeGuess (String guesser, String picker) {
        System.out.println(guesser + ", guess the number " + picker + " chose: ");
        Scanner input = new Scanner(System.in);

        while (input.hasNextInt()) {
            System.out.println("Input not a valid number.\n" + guesser + ", guess the number " + picker + " chose: ");

            input.next();
        }

        return Integer.parseInt(input.nextLine());

    }

    public static void playGame (Player guesser, int target, Player picker) {
        while(guesser.guess != target) {
            ++ picker.score;
            if (guesser.guess > target) {
                System.out.println(guesser.name + ", your number is too high.");
            }else {
                System.out.println(guesser.name + ", your number is too low.");
            }

            guesser.guess = makeGuess(guesser.name, picker.name);
        }
    }

    public static class Player {
        String name;
        int score = 0;
        int guess;

    }

}


