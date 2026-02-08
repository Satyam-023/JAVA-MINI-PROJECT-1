package Phase10;

public class CleanerThread implements Runnable {

    private final InMemoryDB<?> db;

    public CleanerThread(InMemoryDB<?> db) {
        this.db = db;
    }

    @Override
    public void run() {
        while (true) {
            db.cleanupExpiredKeys();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {}
        }
    }
}
