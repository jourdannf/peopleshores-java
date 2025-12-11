package hellojava;

public class Loops {
    public static void main(String[] args) {
        int num = 20;
        int sum = 0;

        while (num > 0){
            sum += num;
            num -= 1;
        }

        System.out.println("Sum: " + sum);
    }
}
