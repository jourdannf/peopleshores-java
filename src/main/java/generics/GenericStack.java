package generics;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class GenericStack<T> implements MyQueue<T> {
    private int size = 0;
    Object[] items = new Object[size];

    void push(T item) {
        ++size;
        Object[] temp = new Object[size];
        temp[0] = item;

        for (int i = 1; i < size; ++i) {
            temp[i] = items[i-1];
        }

        this.items = temp.clone();

    }

    T top() {
        if (size == 0) {
            return null;
        }

        return (T) items[0];
    }

    void pop() {
        --size;

        Object[] temp = new Object[size];

        for (int i = 0; i < size; ++i) {
            temp[i] = items[i + 1];
        }

        items = temp.clone();
    }

    @Override
    public void put(T element) {
       push(element);
    }

    @Override
    public T get() {
        return this.top();
    }

    @Override
    public T poll() {
        T elem = (T) this.top();
        this.pop();
        return elem;
    }

    @Override
    public int getSize(){
        return this.size();
    }

    @Override
    public boolean isEmpty(){
        return this.size == 0;
    }

    int size() {
        return this.size;
    }
}
