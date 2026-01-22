package generics;

import java.security.spec.RSAOtherPrimeInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Generics {
    public static void main(String[] args) {
        List<Integer> intsList = Arrays.asList(1, 5, 7, 2, 3);
        List<String> strsList = Arrays.asList("Java", "World", "Hello");
        System.out.println(reverse(intsList)); // Expected: [3, 2, 7, 5, 1]
        System.out.println(reverse(strsList)); // Expected: ["Hello", "World", "Java"]

        GenericStack<String> stack = new GenericStack<>();
        stack.push("World");
        stack.put("Cruel");
        stack.put("Hello");
        System.out.println(stack.top()); // Expected: "Hello"
        stack.pop();
        System.out.println(stack.poll()); // Expected: "Cruel"
        System.out.println(stack.get()); // Expected: "World
        System.out.println(stack.size()); // Expected: 1

        GenericStack<Integer> intStack = new GenericStack<>();
        intStack.push(5);
        intStack.push(3);
        intStack.push(7);
        System.out.println(emptyAndGetGreatest(intStack)); // Expected: 7
        System.out.println(intStack.size()); // Expected: 0

        System.out.println("\nArrayList");
        MyArrayList<String> stringArrayList = new MyArrayList<>();
        stringArrayList.add("Hello");
        stringArrayList.add("World");
        System.out.println(stringArrayList.getSize());
        stringArrayList.add("Kind");
        stringArrayList.add("Heart");
        System.out.println(stringArrayList.getSize());
        System.out.println(stringArrayList.at("World"));
        System.out.println(stringArrayList.get(3));
        stringArrayList.remove("Hello");
        System.out.println(stringArrayList.getSize());
        System.out.println(stringArrayList.get(0));

        System.out.println("\nLinked List");
        MyLinkedList<Integer> intLinkedList = new MyLinkedList<>();
        intLinkedList.add(1);
        intLinkedList.add(2);
        intLinkedList.add(3);
        System.out.println(intLinkedList.getSize());
        System.out.println(intLinkedList.at(2));
        intLinkedList.remove(3);
        System.out.println(intLinkedList.getSize());
        System.out.println(intLinkedList.get(0));

        System.out.println("\nFIFO Queue");
        MyFIFOQueue<Integer> intFIFOQueue = new MyFIFOQueue<>();
        intFIFOQueue.put(10);
        intFIFOQueue.put(20);
        intFIFOQueue.put(8);
        intFIFOQueue.put(18);
        System.out.println(intFIFOQueue.getSize());
        System.out.println(intFIFOQueue.get());
        System.out.println(intFIFOQueue.poll());
        System.out.println(intFIFOQueue.getSize());
        System.out.println(intFIFOQueue.get());

        System.out.println("\nMy Map Structure");
        MyMapStructure<String, Integer> feelings = new MyMapStructure<>();
        feelings.insert("Happy", 10);
        feelings.insert("Sad", 2);
        feelings.insert("Indifference", 9);
        System.out.println(feelings.getKeys());
        System.out.println(feelings.getValues());
        System.out.println(feelings.isEmpty());
        System.out.println(feelings.get("Sad"));
    }

    public static <T> List<T> reverse(List<T> items) {
        List<T> reversedItems = new ArrayList<>(items.size());

        for (int i = 0; i < items.size(); ++i) {
            reversedItems.add(items.get(items.size() - i - 1));
        }

        return reversedItems;
    }

    public static <T extends Comparable<T>> T emptyAndGetGreatest(GenericStack<T> stack) {
        T max = stack.top();
        int initialSize = stack.size();

        for(int i = 0; i < initialSize; ++i) {
            max = max.compareTo(stack.top()) < 0 ? stack.top() : max;
            stack.pop();
        }

        return max;
    }
}
