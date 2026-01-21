package generics;

public interface MyMap<K, V> extends MyCollection<K> {
    void insert (K key, V value);
    V get(K key);
    MyList<K> getKeys();
    MyList<V> getValues();
}
