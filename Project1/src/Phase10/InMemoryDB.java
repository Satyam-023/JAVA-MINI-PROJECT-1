package Phase10;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDB<T> {

    private final Map<Integer, Entry<T>> store = new ConcurrentHashMap<>();
    private volatile boolean running = true;

    /* ---------- Lifecycle ---------- */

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

    /* ---------- PUT ---------- */

    public void put(Integer key, T value) {
        ensureRunning();
        store.put(key, new Entry<>(value, -1));
    }

    public void put(Integer key, T value, long ttl) {
        ensureRunning();

        if (ttl <= 0) {
            throw new InvalidTTLException(ttl);
        }

        long expiryTime = System.currentTimeMillis() + ttl;
        store.put(key, new Entry<>(value, expiryTime));
    }

    /* ---------- GET ---------- */

    public T get(Integer key) {
        Entry<T> entry = store.get(key);

        if (entry == null) {
            throw new KeyNotFoundException(key);
        }

        if (entry.isExpired()) {
            // atomic conditional removal
            store.remove(key, entry);
            throw new KeyNotFoundException(key);
        }

        return entry.getValue();
    }

    /* ---------- DELETE ---------- */

    public void delete(Integer key) {
        ensureRunning();

        Entry<T> removed = store.remove(key);
        if (removed == null) {
            throw new KeyNotFoundException(key);
        }
    }

    /* ---------- TTL CLEANUP ---------- */

    public void cleanupExpiredKeys() {
        for (Map.Entry<Integer, Entry<T>> e : store.entrySet()) {
            if (e.getValue().isExpired()) {
                // safe under ConcurrentHashMap
                store.remove(e.getKey(), e.getValue());
            }
        }
    }
}
