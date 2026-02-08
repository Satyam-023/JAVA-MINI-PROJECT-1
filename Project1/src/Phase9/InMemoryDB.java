package Phase9;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class InMemoryDB<T> {

    private final Map<Integer, Entry<T>> store = new HashMap<>();
    private volatile boolean running = true;

    // Lifecycle
    public void start() {
        running = true;
    }

    public void stop() {
        running = false;
    }

    private void ensureRunning() {
        if (!running) {
            throw new DatabaseStoppedException("Database is stopped");
        }
    }

    // PUT
    public synchronized void put(Integer key, T value, long ttl) {
        ensureRunning();

        if (ttl <= 0) {
            throw new InvalidTTLException(ttl);
        }

        long expiryTime = System.currentTimeMillis() + ttl;
        store.put(key, new Entry<>(value, expiryTime));
    }

    // PUT (no TTL)
    public synchronized void put(Integer key, T value) {
        ensureRunning();
        store.put(key, new Entry<>(value, -1));
    }

    // GET
    public synchronized T get(Integer key) {
        Entry<T> entry = store.get(key);

        if (entry == null) {
            throw new KeyNotFoundException(key);
        }

        if (entry.isExpired()) {
            store.remove(key);
            throw new KeyNotFoundException(key);
        }

        return entry.getValue();
    }

    // DELETE
    public synchronized void delete(Integer key) {
        ensureRunning();

        if (!store.containsKey(key)) {
            throw new KeyNotFoundException(key);
        }

        store.remove(key);
    }

    // Background cleanup support
    public synchronized void cleanupExpiredKeys() {
        Iterator<Map.Entry<Integer, Entry<T>>> it = store.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().isExpired()) {
                it.remove();
            }
        }
    }
}
