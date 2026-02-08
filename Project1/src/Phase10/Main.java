package Phase10;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        InMemoryDB<String> db = new InMemoryDB<>();

        new Thread(new CleanerThread(db)).start();

        Thread t1 = new Thread(() -> db.put(1, "A", 2000));
        Thread t2 = new Thread(() -> db.put(1, "B", 3000));

        t1.start();
        t2.start();

        Thread.sleep(4000);

        try {
            System.out.println(db.get(1));
        } catch (KeyNotFoundException e) {
            System.out.println(e.getMessage()); // expired
        }
    }
}
