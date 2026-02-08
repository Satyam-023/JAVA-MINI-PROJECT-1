package Phase8;

public class CleanerThread implements Runnable {

    private final InMemoryDB<?> db;

    public CleanerThread(InMemoryDB<?> db) {
        this.db = db;
    }

    @Override
    public void run() {
        while (db.isRunning()) {
            db.cleanupExpiredKeys();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {
            }
        }
    }
}
