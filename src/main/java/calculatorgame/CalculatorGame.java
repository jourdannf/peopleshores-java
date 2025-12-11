package calculatorgame;

public class CalculatorGame {
    public static void main(String[] args) {
        Player jour = new Player("Jourdann", 27);
        HighScore highScore = new HighScore(jour, 100);

        System.out.println(jour);
        System.out.println(highScore);
    }

    record Player(String name, int age) {}
    record HighScore(Player name, int score) {}
}
