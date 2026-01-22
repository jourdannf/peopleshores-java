package generics;

public class MyFIFOQueue<T> implements MyQueue<T> {
    private Object[] items;
    private int size = 0;


    @Override
    public void put(T element) {
        ++size;
        Object[] temp = new Object[size];

        temp[0] = element;

        for (int i = 1; i < size; ++i) {
            temp[i] = items[i-1];
        }

        items = temp.clone();
    }

    @Override
    public T get() {
        return (T) items[size-1];
    }

    @Override
    public T poll() {
        T elem = get();

        --size;
        Object[] temp = new Object[size];

        for (int i = 0; i < size; ++i) {
            temp[i] = items[i];
        }

        return elem;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}
