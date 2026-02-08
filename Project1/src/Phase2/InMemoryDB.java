package Phase2;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDB<T> {

    private Map<Integer, Entry<T>> store;

    public InMemoryDB() {
        store = new HashMap<>();
    }

    // PUT
    public void put(Integer key, T value) {
        store.put(key, new Entry<>(value));
    }

    // GET
    public T get(Integer key) {
        Entry<T> entry = store.get(key);
        return (entry != null) ? entry.getValue() : null;
    }

    // DELETE
    public void delete(Integer key) {
        store.remove(key);
    }
}
