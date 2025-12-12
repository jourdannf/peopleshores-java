package hellojava;

public class Factorial {
    public static void main(String[] args) {
        int toFind = 3;
        int result = 1;
        while (toFind != 0) {
            result *= toFind;
            toFind -= 1;
        }
        System.out.println(result);
    }
}
