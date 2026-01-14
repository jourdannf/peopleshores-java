package lists;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Lists {
    public static void main(String[] args) {
        List<Integer> numbers = generateNumberList(5, 10);

        List<Integer> numList = new ArrayList<>(List.of(1,3,2,4,7));

        int sum = sumNumberList(numList);
        int multipliedTotal = multiplyNumberList(numList);
        double ratio = (double) sum / multipliedTotal;

        System.out.println("List: " + numList);
        System.out.println("Summed: " + sum);
        System.out.println("Multiplied: " + multipliedTotal);
        System.out.println("Ration of Summed to Multiplied: " + String.format("%.5f", ratio));
    }

    public static int sumNumberList(List<Integer> numList) {
        int sum = 0;

        for (Integer num : numList) {
            sum += num;
        }

        return sum;
    }

    public static List<Integer> generateNumberList(int count, int max) {
        List<Integer> numbers = new LinkedList<Integer>();

        for (int i = 0; i < count; i ++) {
            numbers.add((int) (Math.random() * max) + 1);
        }

        return numbers;
    }

    public static int multiplyNumberList(List<Integer> numList) {
        int total = 1;

        for (Integer num : numList) {
            total *= num;
        }

        return total;
    }
}
