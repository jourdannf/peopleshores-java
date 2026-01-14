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

        //Calculate average ratio for 1000+ randomly generated lists

        double sumOfRatios = 0;
        int AMT_OF_LISTS_TO_GENERATE = 15000;

        for (int i = 0; i < AMT_OF_LISTS_TO_GENERATE; ++i) {
            List<Integer> numbersList = generateNumberList(5, 10);
            int numsSum = sumNumberList(numbersList);
            int numsMultipliedTotal = multiplyNumberList(numbersList);
            sumOfRatios += (double) numsSum/numsMultipliedTotal;
        }

        System.out.println("Average Ratio of Sums: " + sumOfRatios/AMT_OF_LISTS_TO_GENERATE);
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
