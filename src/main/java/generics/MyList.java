package generics;

public interface MyList<T> extends MyCollection<T> {
    void add(T element);
    T get(int index);
    void remove(Object o);
    int at(Object o);
}
