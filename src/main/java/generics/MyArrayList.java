package generics;

import java.util.Arrays;

public class MyArrayList<T> implements MyList<T>{
    private int size = 0;
    private Object[] items;

    @Override
    public void add(T element){
        size ++;
        Object[] temp = new Object[size];

        for (int i = 0; i < size - 1; ++i) {
            temp[i] = items[i];
        }

        temp[size - 1] = element;

        items = temp.clone();
    }

    @Override
    public T get(int index){
        return (T) items[index];
    }

    @Override
    public void remove(Object o){
        --size;
        Object[] temp = new Object[size];
        int index = -1;

        index = at(o);

        if (index == 0) {
            for (int i = 0; i < size; ++i) {
                temp[i] = items[i + 1];
            }

        }else if (index > 0) {
            for (int i = 0; i < index; ++i) {
                temp[i] = items[i];
            }

            for(int i = index + 1; i < size; ++i) {
                temp[i] = items[i];
            }
        }

        items = temp.clone();
    }

    @Override
    public int at(Object o){
        for (int i = 0; i < size; ++i) {
            if (o.equals(items[i])) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        return Arrays.toString(items);
    }
}
