package lists;

import java.util.ArrayList;
import java.util.List;

public class Lists {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<Integer>();
        numbers.add(1);
        numbers.add(50);
        numbers.add(23);
        numbers.add(7);
        numbers.add(16);

        Integer sum = 0;
        for(Integer number : numbers) {
            sum += number;
        }

        System.out.println("Sum: " + sum);
    }
}
