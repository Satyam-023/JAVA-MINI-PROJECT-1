package Phase8;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        InMemoryDB<String> db = new InMemoryDB<>();

        Thread cleaner = new Thread(new CleanerThread(db));
        cleaner.start();

        db.put(1, "Hello", 2000); // expires in 2 sec
        db.put(2, "World", 5000); // expires in 5 sec

        Thread.sleep(3000);

        System.out.println(db.get(1)); // null (cleaned)
        System.out.println(db.get(2)); // World

        db.stop();
    }
}
