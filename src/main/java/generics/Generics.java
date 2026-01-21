package generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Generics {
    public static void main(String[] args) {
        List<Integer> intsList = Arrays.asList(1, 5, 7, 2, 3);
        List<String> strsList = Arrays.asList("Java", "World", "Hello");
        System.out.println(reverse(intsList)); // Expected: [3, 2, 7, 5, 1]
        System.out.println(reverse(strsList)); // Expected: ["Hello", "World", "Java"]

        GenericStack<String> stack = new GenericStack<>();
        stack.push("World");
        stack.push("Hello");
        System.out.println(stack.top()); // Expected: "Hello"
        stack.pop();
        System.out.println(stack.top()); // Expected: "World"
        System.out.println(stack.size()); // Expected: 1
    }

    public static <T> List<T> reverse(List<T> items) {
        List<T> reversedItems = new ArrayList<>(items.size());

        for (int i = 0; i < items.size(); ++i) {
            reversedItems.add(items.get(items.size() - i - 1));
        }

        return reversedItems;
    }


}
