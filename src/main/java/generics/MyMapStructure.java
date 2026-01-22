package generics;



public class MyMapStructure <K,V> implements MyMap<K, V> {
    MyArrayList<K> keys = new MyArrayList<>();
    MyArrayList<V> values = new MyArrayList<>();
    int size = 0;

    @Override
    public void insert(K key, V value) {
        if (keys.at(key) == -1) {
            keys.add(key);
            values.add(value);
        }
    }

    @Override
    public V get(K key) {
        int idx = keys.at(key);
        V elem = null;

        if (idx != -1) {
            elem = values.get(idx);
        }

        return elem;
    }

    @Override
    public MyList<K> getKeys() {
        return keys;
    }

    @Override
    public MyList<V> getValues() {
        return values;
    }

    @Override
    public int getSize() {
        return keys.getSize();
    }

    @Override
    public boolean isEmpty() {
        return getSize() == 0;
    }
}
