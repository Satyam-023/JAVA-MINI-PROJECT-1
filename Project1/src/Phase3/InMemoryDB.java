package Phase3;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDB<T> {

    private Map<Integer, Entry<T>> store = new HashMap<>();

    // PUT without TTL
    public void put(Integer key, T value) {
        store.put(key, new Entry<>(value, -1));
    }

    // PUT with TTL (in milliseconds)
    public void put(Integer key, T value, long ttl) {
        if (ttl <= 0) {
            throw new IllegalArgumentException("TTL must be greater than 0");
        }
        long expiryTime = System.currentTimeMillis() + ttl;
        store.put(key, new Entry<>(value, expiryTime));
    }

    // GET
    public T get(Integer key) {
        Entry<T> entry = store.get(key);

        if (entry == null) {
            return null;
        }

        if (entry.isExpired()) {
            store.remove(key); // cleanup on access
            return null;
        }

        return entry.getValue();
    }

    // DELETE
    public void delete(Integer key) {
        store.remove(key);
    }
}
