package Phase6;

import java.util.Random;

public class CommandExecutor implements Runnable {

    private final InMemoryDB<String> db;
    private final Random random = new Random();

    public CommandExecutor(InMemoryDB<String> db) {
        this.db = db;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            int key = random.nextInt(10);

            db.put(key, "Value-" + Thread.currentThread().getName());
            db.get(key);
            db.delete(key);
        }
    }
}
