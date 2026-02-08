package Phase7;

public class Main {

    public static void main(String[] args) {

        InMemoryDB<String> db = new InMemoryDB<>();

        db.put(1, "Hello");
        System.out.println(db.get(1)); // Hello

        db.stop();

        try {
            db.put(2, "World"); // ❌ exception
        } catch (DatabaseStoppedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(db.get(1)); // null (DB stopped)

        db.start();

        db.put(3, "Restarted");
        System.out.println(db.get(3)); // Restarted
    }
}
