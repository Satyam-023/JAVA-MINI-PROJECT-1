package Phase8;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class InMemoryDB<T> {

    private final Map<Integer, Entry<T>> store = new HashMap<>();
    private volatile boolean running = true;

    // PUT with TTL
    public synchronized void put(Integer key, T value, long ttl) {
        if (ttl <= 0) {
            throw new IllegalArgumentException("TTL must be > 0");
        }
        long expiryTime = System.currentTimeMillis() + ttl;
        store.put(key, new Entry<>(value, expiryTime));
    }

    // GET (lazy + safe)
    public synchronized T get(Integer key) {
        Entry<T> entry = store.get(key);

        if (entry == null) return null;

        if (entry.isExpired()) {
            store.remove(key);
            return null;
        }

        return entry.getValue();
    }

    // DELETE
    public synchronized void delete(Integer key) {
        store.remove(key);
    }

    // CLEANUP (background thread)
    public synchronized void cleanupExpiredKeys() {
        Iterator<Map.Entry<Integer, Entry<T>>> it = store.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<Integer, Entry<T>> mapEntry = it.next();
            if (mapEntry.getValue().isExpired()) {
                it.remove(); // ✅ safe removal
            }
        }
    }

    public void stop() {
        running = false;
    }

    public boolean isRunning() {
        return running;
    }
}
