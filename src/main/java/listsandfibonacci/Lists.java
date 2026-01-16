package listsandfibonacci;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Lists {
    private static List<List<Integer>> permutations = new ArrayList<>();
    private static int[] numbersForPermutation = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    private static boolean[] visited;

    public static void main(String[] args) {
        try {
            List<Integer> numbers = generateNumberList(5, 10);

        }catch (ListException e) {
            System.out.println(e.getMessage());
        }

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
            try {
                List<Integer> numbersList = generateNumberList(5, 10);
                int numsSum = sumNumberList(numbersList);
                int numsMultipliedTotal = multiplyNumberList(numbersList);
                sumOfRatios += (double) numsSum/numsMultipliedTotal;
            }catch (ListException e) {
                System.out.println(e.getMessage());
            }

        }

        System.out.println("Average Ratio of Sums: " + sumOfRatios/AMT_OF_LISTS_TO_GENERATE);

        visited = new boolean[numbersForPermutation.length];
        List<Integer> path = new ArrayList<>();
        getAllPermutations(path, permutations);

        sumOfRatios = 0;
        for (int i = 0; i < permutations.size(); ++i) {
            int actualSum = sumNumberList(permutations.get(i));
            int actualMultipliedTotals = multiplyNumberList(permutations.get(i));
            sumOfRatios += (double) actualSum/ actualMultipliedTotals;
        }

        System.out.println(permutations.size());

        System.out.println("Actual Ratio of Sums: " + sumOfRatios/permutations.size());

        List<Integer> numsList = new ArrayList<>();
        customContains(numsList, "str");
        numsList.contains("str");

    }

    public static int sumNumberList(List<Integer> numList) {
        int sum = 0;

        for (Integer num : numList) {
            sum += num;
        }

        return sum;
    }

    public static List<Integer> generateNumberList(int count, int max) throws ListException {
        List<Integer> numbers = new LinkedList<Integer>();

        if (max <= 0) {
            throw new ListException("Unable to generate list because max is less than or equal to zero");
        }

        if (count < 1) {
            throw new ListException("Unable to generate list because count is less than 1.");
        }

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

    public static void getAllPermutations(List<Integer> path, List<List<Integer>> res) {
        if (path.size() == 5) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < numbersForPermutation.length; ++i) {
            if (!visited[i]) {
                visited[i] = true;
                path.add(numbersForPermutation[i]);
                getAllPermutations(path, res);
                path.remove(path.size() - 1);
                visited[i] = false;
            }
        }
    }

    public static boolean customContains(List<Integer> numbers, Object o) {
        if (!(o instanceof Integer)) {
            throw new ListContainsException("You need to check for an integer value");
        }else {
            return numbers.contains(o);
        }
    }
}
