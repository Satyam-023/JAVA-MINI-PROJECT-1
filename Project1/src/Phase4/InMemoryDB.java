package Phase4;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDB<T> {

    private Map<Integer, Entry<T>> store = new HashMap<>();

    // PUT without TTL
    public void put(Integer key, T value) {
        store.put(key, new Entry<>(value, -1));
    }

    // PUT with TTL
    public void put(Integer key, T value, long ttl) {
        if (ttl <= 0) {
            throw new IllegalArgumentException("TTL must be > 0");
        }
        long expiryTime = System.currentTimeMillis() + ttl;
        store.put(key, new Entry<>(value, expiryTime));
    }

    // GET with lazy expiration
    public T get(Integer key) {
        Entry<T> entry = store.get(key);

        if (entry == null) {
            return null;
        }

        if (entry.isExpired()) {
            store.remove(key); // lazy deletion
            return null;
        }

        return entry.getValue();
    }

    // DELETE
    public void delete(Integer key) {
        store.remove(key);
    }
}
