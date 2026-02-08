package Phase4;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        InMemoryDB<String> db = new InMemoryDB<>();

        db.put(4, "hello", 2000); // 2 seconds TTL

        Thread.sleep(3000); // wait for expiry

        System.out.println(db.get(4)); // null (expired & removed)
    }
}
