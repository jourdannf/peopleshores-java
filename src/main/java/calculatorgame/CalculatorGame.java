package calculatorgame;
import java.util.Scanner;

public class CalculatorGame {
    public static void main(String[] args) {
        Player jour = new Player("Jourdann", 27);
        HighScore highScore = new HighScore(jour, 100);

//        System.out.println(jour);
        System.out.println(createPlayer());
        System.out.println(addQuestion(2, 2));
        System.out.println(highScore);
    }

    static Player createPlayer() {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = input.nextLine();

        System.out.println("Enter your age: ");
        int age = input.nextInt();

        return new Player(name, age);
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

    record Player(String name, int age) {}
    record HighScore(Player name, int score) {}
}
