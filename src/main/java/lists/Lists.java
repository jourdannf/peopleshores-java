package lists;

import java.util.ArrayList;
import java.util.List;

public class Lists {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<Integer>();
        for (int i = 0; i < 5; ++i) {
            numbers.add((int)(Math.random() * 10));
        }

        System.out.println("Sum: " + sumNumberList(numbers));
    }

    public static int sumNumberList(List<Integer> numList) {
        int sum = 0;

        for (Integer num : numList) {
            sum += num;
        }

        return sum;
    }
}
