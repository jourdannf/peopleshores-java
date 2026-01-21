package generics;

import java.util.LinkedList;
import java.util.List;

public class GenericStack<T> {
    private int size = 0;
    List<T> items = new LinkedList<>();

    void push(T item) {
        LinkedList<T> linkedListItems = (LinkedList<T>) items;
        linkedListItems.offerFirst(item);
        ++size;
    }

    T top() {
        LinkedList<T> linkedListItems = (LinkedList<T>) items;
        return (T) linkedListItems.getFirst();
    }

    void pop() {
        LinkedList<T> linkedListItems = (LinkedList<T>) items;
        linkedListItems.removeFirst();
        --size;
    }

    int size() {
        return this.size;
    }
}
