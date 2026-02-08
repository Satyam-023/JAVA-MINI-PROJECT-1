package Phase7;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDB<T> {

    private final Map<Integer, Entry<T>> store = new HashMap<>();

    // 🔑 lifecycle flag
    private volatile boolean running = true;

    // START command
    public void start() {
        running = true;
    }

    // STOP command
    public void stop() {
        running = false;
    }

    // PUT
    public synchronized void put(Integer key, T value) {
        if (!running) {
            throw new DatabaseStoppedException("Database is stopped");
        }
        store.put(key, new Entry<>(value));
    }

    // GET
    public synchronized T get(Integer key) {
        if (!running) {
            return null; // allowed behavior
        }
        Entry<T> entry = store.get(key);
        return entry == null ? null : entry.getValue();
    }

    // DELETE
    public synchronized void delete(Integer key) {
        if (!running) {
            throw new DatabaseStoppedException("Database is stopped");
        }
        store.remove(key);
    }
}
