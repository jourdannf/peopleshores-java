package listsandfibonacci;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exceptions {
    public static void main(String[] args) {

        System.out.println(fibList(Arrays.asList(1, 5, 3, 2, 5, -3, -2, 1, -4)));
        System.out.println(fibListRefactored(Arrays.asList(1, 5, 3, 2, 5, -3, -2, 1, -4)));
    }

    public static int fib(int n) {
        if (n < 0) {
            throw new FibonacciException(n);
        }

        if (n == 0 || n == 1) {
            return 1;
        } else {
            return fib(n-1) + fib(n-2);
        }


    }

    public static List<Integer> fibList(List<Integer> n_list) {
        int counter = 0;
        List<Integer> res = new ArrayList<>();

        for (int n : n_list) {
            try {
                res.add(fib(n));
            }catch (FibonacciException s) {
                ++counter;
            }
        }

        System.err.println("Error Count: " + counter);

        return res;
    }

    public static List<Integer> fibListRefactored(List<Integer> n_list) {
        int counter = 0;
        List<Integer> res = new ArrayList<Integer>();

        for (int n :n_list) {
            if (n < 0) {
                ++counter;
            }else {
                res.add(fib(n));
            }
        }

        System.err.println("Error Count: " + counter);

        return res;
    }
}
