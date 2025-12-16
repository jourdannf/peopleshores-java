package hellojava;

import java.util.Arrays;

public class Algorithms {
    public static void main(String[] args) {
        System.out.println(search(new int[]{1, 3, 5, 7, 9}, 4));
        System.out.println(search(new int[]{1, 3, 1, 5, 3}, 3));
        System.out.println(search(new int[5], 0));

        System.out.println(Arrays.toString(sort(new int[]{1,5,3})));
        System.out.println(Arrays.toString(sort(new int[]{1, 2, 3, 4, 5, 6})));
        System.out.println(Arrays.toString(sort(new int[]{1, 5, 1, 3, 7, 9, 1})));

        System.out.println(binarySearch(new int []{1,4,6,7,10,15,18}, 15));
        System.out.println(binarySearch(new int []{1,4,6,7,10,15,18}, -4));
    }
    public static boolean search(int[] toSearch, int target) {
         for (int num : toSearch) {
             if (num == target){
                return true;
             }
        }
        return false;
    }

    public static int[] sort(int[] toSort) {
        boolean swapped = false;

        do {
            swapped = false;
            for (int i = 0; i < toSort.length - 1; ++i) {
                int currentNum = toSort[i];
                int nextNum = toSort[i + 1];

                if (currentNum > nextNum) {
                    toSort[i] = nextNum;
                    toSort[i + 1] = currentNum;
                    swapped = true;

                }
            }
        }while (swapped);

        return toSort;
    }

    public static boolean binarySearch(int[] toSearch, int target) {
        int start = 0;
        int end = toSearch.length;

        while (start <= end) {
            int middle = (end + start) / 2;

            if (toSearch[middle] == target) {
                return true;
            }

            if (target > toSearch[middle]) {
                start = middle + 1;
            }else {
                end = middle - 1;
            }
        }
        return false;
    }
}
