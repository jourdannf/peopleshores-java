package calculatorgame;

public class CalculatorGame {
    public static void main(String[] args) {
        Player na = new Player("Jourdann", 27);

        System.out.println(na);
    }

    record Player(String name, int age) {}
}
