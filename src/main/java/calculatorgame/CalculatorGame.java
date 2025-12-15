package calculatorgame;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class CalculatorGame {
    public static void main(String[] args) {
        Player jour = new Player("Jourdann", 27);
        HighScore highScore = new HighScore(jour, 100);

        HighScore[] highScores = new HighScore[5];
        int length = 5;

        Player p = createPlayer();

        System.out.println("Which quiz did you want to take?\n" +
                "1. Addition\n 2. Modulo \n 3. Exponential\n " +
                "4. Boolean\n 5. Print out your scores");

        Scanner input = new Scanner(System.in);

        String option = input.nextLine();

        int score = 0;
        int index = 0;

        while(!option.equalsIgnoreCase("exit")) {
            findHighestScore(highScores);

            int opt = Integer.parseInt(option);

            if (opt == 1) {
                score = addQuiz(5);
            }else if (opt == 2) {
                score = moduloQuiz(5);
            }else if (opt == 3) {
                score = powerQuiz(5);
            }else if (opt == 4) {
                score = boolQuiz(5);
            }else if (opt == 5) {
                System.out.println(Arrays.toString(highScores));
            }

            if (index > length - 1) {
                index = 0;
            }

            highScores[index] = new HighScore(p, score);

            index ++;
            System.out.println("Which quiz did you want to take?\n" +
                    "1. Addition\n 2. Modulo \n 3. Exponential\n " +
                    "4. Boolean\n 5. Print out your scores");
            option = input.nextLine();
        }

        HighScore pHighScore = new HighScore(p, score);
        System.out.println(pHighScore);
    }

    static Player createPlayer() {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = input.nextLine();

        System.out.println("Enter your age: ");
        int age = input.nextInt();

        return new Player(name, age);
    }

    static void findHighestScore(HighScore[] playerScores) {
        int bestScore = 0;

        for (HighScore s : playerScores) {
            if (s != null && s.score() > bestScore) {
                bestScore = s.score();
            }

        }
        System.out.println("Score to Beat: " + bestScore);
    }

    public static boolean addQuestion(int a, int b){
        //Returns true if player's addition is correct
        //Returns false if player's addition is wrong

        int finalAns = a + b;

        Scanner input = new Scanner(System.in);

        System.out.println("What's the result of " + a + " + " + b + "?");
        int playerAns = input.nextInt();

        if (playerAns == finalAns) {
            return true;
        }

        return false;
    }

    public static int addQuiz(int length) {
        int score = 0;

        for (int i = 0; i < length; i ++){
            int a = (int) (Math.random() * 100) + 1;
            int b = (int) (Math.random() * 100) + 1;

            if (addQuestion(a, b)) {
                score++;
            }
        }

        return score;
    }

    public static boolean moduloQuestion(int a, int b){
        //Returns true if player's addition is correct
        //Returns false if player's addition is wrong

        int finalAns = a % b;

        Scanner input = new Scanner(System.in);

        System.out.println("What's the result of " + a + " % " + b + "?");
        int playerAns = input.nextInt();

        if (playerAns == finalAns) return true;

        return false;
    }

    public static int moduloQuiz(int length) {
        int score = 0;
        int a = (int) (Math.random() * 100) + 1;
        int b = (int) (Math.random() * 100) + 1;

        for (int i = 0; i < length; i++ ){
            if (moduloQuestion(a, b)) {
                score ++;
            }
        }

        return score;
    }

    public static boolean powerQuestion(int a , int b) {
        int finalAns = (int) Math.pow(a, b);

        Scanner input = new Scanner(System.in);
        System.out.println("What is " + a + " to the power of " + b + "?");

        int playerAns = input.nextInt();

        if (playerAns == finalAns) {
            return true;
        }

        return false;
    }

    public static int powerQuiz(int length) {
        int score = 0;

        for (int i = 0; i < length; i ++){
            int a = (int) (Math.random() * 100) + 1;
            int b = (int) (Math.random() * 100) + 1;

            if(powerQuestion(a,b)) {
                score ++;
            }
        }

        return score;
    }

    public static boolean boolQuestion(boolean a, boolean b, String playerAns){

        Scanner input = new Scanner(System.in);

        String finalAns = String.valueOf(a && b);



        return playerAns.equalsIgnoreCase(finalAns);

    }

    public static int boolQuiz(int length) {
        int score = 0;

        Scanner input = new Scanner(System.in);

        boolean a = new Random().nextBoolean();
        boolean b = new Random().nextBoolean();
        System.out.println(a + " AND " + b + "?");

        String ans = input.nextLine();

        for (int i = 0; i < length; i ++) {

            if (!(ans.equalsIgnoreCase("true") || ans.equalsIgnoreCase("false"))) {
                do {
                    System.out.println("Answer not recognized. Please try again.");
                    ans = input.nextLine();
                }while (!(ans.equalsIgnoreCase("true") || ans.equalsIgnoreCase("false")));
            }

            if (boolQuestion(a, b, ans)) {
                score++;
            }

            a = new Random().nextBoolean();
            b = new Random().nextBoolean();
            System.out.println(a + " AND " + b + "?");

            ans = input.nextLine();

        }

        return score;
    }



    record Player(String name, int age) {}
    record HighScore(Player name, int score) {}
}
