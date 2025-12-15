package hellojava;

public class Algorithms {
    public static void main(String[] args) {
        System.out.println(search(new int[]{1, 3, 5, 7, 9}, 4));
        System.out.println(search(new int[]{1, 3, 1, 5, 3}, 3));
        System.out.println(search(new int[5], 0));
    }

    public static boolean search(int[] toSearch, int target) {
        for(int num : toSearch) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }
}
