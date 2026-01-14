package lists;

import java.util.ArrayList;
import java.util.List;

public class Lists {
    public static void main(String[] args) {
        List<Integer> numbers = generateNumberList(5, 10);

        System.out.println("Sum: " + sumNumberList(numbers));
    }

    public static int sumNumberList(List<Integer> numList) {
        int sum = 0;

        for (Integer num : numList) {
            sum += num;
        }

        return sum;
    }

    public static List<Integer> generateNumberList(int count, int max) {
        List<Integer> numbers = new ArrayList<Integer>();

        for (int i = 0; i < count; i ++) {
            numbers.add((int) (Math.random() * max) + 1);
        }

        return numbers;
    }

    public static int mulitplyNumberList(List<Integer> numList) {
        int total = 1;

        for (Integer num : numList) {
            total *= num;
        }

        return total;
    }
}
