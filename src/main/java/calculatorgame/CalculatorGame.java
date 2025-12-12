package calculatorgame;
import java.util.Scanner;

public class CalculatorGame {
    public static void main(String[] args) {
        Player jour = new Player("Jourdann", 27);
        HighScore highScore = new HighScore(jour, 100);

//        System.out.println(jour);
        System.out.println(createPlayer());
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

    record Player(String name, int age) {}
    record HighScore(Player name, int score) {}
}
