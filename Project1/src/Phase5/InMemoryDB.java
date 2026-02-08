package Phase5;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDB<T> {

    // ❌ NOT thread-safe
    private Map<Integer, Entry<T>> store = new HashMap<>();

    public void put(Integer key, T value) {
        store.put(key, new Entry<>(value));
    }

    public T get(Integer key) {
        Entry<T> entry = store.get(key);
        return entry == null ? null : entry.getValue();
    }

    public void delete(Integer key) {
        store.remove(key);
    }
}
