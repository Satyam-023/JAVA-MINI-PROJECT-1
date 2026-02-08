package Phase3;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        InMemoryDB<String> db = new InMemoryDB<>();

        db.put(1, "NoTTL");
        db.put(2, "WithTTL", 2000); // 2 seconds

        System.out.println(db.get(1)); // NoTTL
        System.out.println(db.get(2)); // WithTTL

        Thread.sleep(3000); // wait for expiry

        System.out.println(db.get(2)); // null (expired)
    }
}
