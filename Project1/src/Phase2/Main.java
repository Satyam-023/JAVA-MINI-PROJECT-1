package Phase2;

public class Main {

    public static void main(String[] args) {

        InMemoryDB<String> db = new InMemoryDB<>();

        db.put(1, "Hello");
        db.put(2, "World");

        System.out.println(db.get(1)); // Hello
        System.out.println(db.get(2)); // World

        db.delete(1);
        System.out.println(db.get(1)); // null
    }
}
