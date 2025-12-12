package hellojava;

public class Loops {
    public static void main(String[] args) {


        for (int i = 2; i <= 100; i++) {
            int sum = 0;
            for (int j = 1; j <= i; j++) {
                sum += j;
            }

            int formula = i * (i+1)/2;

            System.out.println("n = " + i);
            System.out.println("sum = " + sum);
            System.out.println("formula = " + formula);
            if (sum == formula) {
                System.out.println("Sum and Formula are equal");
            }else {
                System.out.println("Sum and Formula are not equal");
            }
        }

        System.out.println("Result for 4: " + sumTo(4));
    }

    static int sumTo(int n) {
        int sum = 0;

        while (n > 0){
            sum += n;
            n -= 1;
        }

        return sum;
    }
}
