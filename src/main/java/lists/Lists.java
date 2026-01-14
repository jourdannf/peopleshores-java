package lists;

import java.util.ArrayList;
import java.util.List;

public class Lists {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<Integer>();
        for (int i = 0; i < 5; ++i) {
            numbers.add((int)(Math.random() * 10));
        }

        Integer sum = 0;
        for(Integer number : numbers) {
            System.out.println(number);
            sum += number;
        }

        System.out.println("Sum: " + sum);
    }
}
