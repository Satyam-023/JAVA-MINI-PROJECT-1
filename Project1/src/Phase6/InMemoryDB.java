package Phase6;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDB<T> {

    private final Map<Integer, Entry<T>> store = new HashMap<>();

    // PUT (atomic)
    public synchronized void put(Integer key, T value) {
        store.put(key, new Entry<>(value));
    }

    // GET (atomic)
    public synchronized T get(Integer key) {
        Entry<T> entry = store.get(key);
        return entry == null ? null : entry.getValue();
    }

    // DELETE (atomic)
    public synchronized void delete(Integer key) {
        store.remove(key);
    }
}
