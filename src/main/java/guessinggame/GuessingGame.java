package guessinggame;

import java.io.Console;
import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Hello! Welcome to The Guessing Game.");

        Player playerA = createPlayer("A");
        System.out.println("Did you want to play with a computer? (y/n)");
        String response = input.nextLine();
        while (!(response.equalsIgnoreCase("y") || response.equalsIgnoreCase("n"))) {
            System.out.println("Input is not valid. Please respond with a \"y\" for yes or \"n\" for no.");
            response = input.nextLine();
        }

        System.out.println("How many rounds do you want to play? ");
        while (!input.hasNextInt()) {
            System.out.println("Input is not a valid number.\n How many rounds do you want to play? ");
        }
        int rounds = input.nextInt();

        if (response.equalsIgnoreCase("y")) {
            Player computer = new Player();
            computer.name = "Computer";

            playAgainstCPU(rounds, playerA, computer);
            System.out.println("Final Scores:\n" + playerA.name +"[" + playerA.score +"]\n" + computer.name + "[" + computer.score + "]" );

        }else {
            Player playerB = createPlayer("B");

            playAgainstHuman(rounds, playerA, playerB);
            System.out.println("Final Scores:\n" + playerA.name +"[" + playerA.score +"]\n" + playerB.name + "[" + playerB.score + "]" );

        }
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

        while (!input.hasNextInt()) {
            System.out.println("Input not a valid number.\n" + guesser + ", guess the number " + picker + " chose: ");

            input.next();
        }

        return Integer.parseInt(input.nextLine());

    }

    public static void playRound (Player guesser, int target, Player picker) {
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

    public static void playAgainstHuman (int rounds, Player playerA, Player playerB) {
        for(int i = 0; i < rounds; ++i) {
            System.out.println("\n Round " + (i + 1) + "\n");
            int target = chooseNumber(playerA);
            playerB.guess = makeGuess(playerB.name, playerA.name);

            playRound(playerB, target, playerA);

            target = chooseNumber(playerB);
            playerA.guess = makeGuess(playerA.name, playerB.name);

            playRound(playerA, target, playerB);
        }
    }

    public static void makeCPUGuess (int target, Player playerA) {
//        Random random = new Random();
//
//        int guess = random.nextInt(51);
//
//        while (guess != target) {
//            ++ playerA.score;
//            System.out.println("The computer guessed: " + guess);
//            guess = random.nextInt(50) + 1;
//        }
        ;
        int start = 1;
        int end = 50;

        while (start <= end) {
            int guess = (start + end)/2;

            if (guess == 50) {
                System.out.println("The computer correctly guessed: 50");
            }
            ++playerA.score;

            if (guess == 1) {
                System.out.println("The computer correctly guessed: 1");
            }
            ++playerA.score;

            if (guess == target) {
                System.out.println("The computer correctly guessed: " + guess);
                break;
            }

            ++playerA.score;
            System.out.println("The computer guessed: " + guess);

            if (guess < target) {
                start = guess + 1;
            }else {
                end = guess - 1;
            }
        }

    }

    public static void playAgainstCPU (int rounds, Player playerA, Player computer) {

        for (int i = 0; i < rounds; ++i) {
            System.out.println("\n Round " + (i + 1) + "\n");
            int target = chooseNumber(playerA);

            Random random = new Random();

            makeCPUGuess(target, playerA);

            System.out.println("Okay, now it's time for your turn to guess the computer's chosen number.");

            int guess = makeGuess(playerA.name, "Computer");
            int pick = random.nextInt(50) + 1;

            playRound(playerA, pick, computer);

        }
    }

    public static class Player {
        String name;
        int score = 0;
        int guess;

    }

}


