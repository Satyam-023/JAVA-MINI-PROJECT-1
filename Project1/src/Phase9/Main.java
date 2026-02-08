package Phase9;

public class Main {

    public static void main(String[] args) {

        InMemoryDB<String> db = new InMemoryDB<>();

        try {
            db.put(1, "Hello", 2000);
            System.out.println(db.get(1));

            db.stop();
            db.put(2, "World"); // ❌ DatabaseStoppedException

        } catch (DatabaseStoppedException |
                 KeyNotFoundException |
                 InvalidTTLException e) {

            System.out.println("Error: " + e.getMessage());
        }

        try {
            db.get(99); // ❌ KeyNotFoundException
        } catch (KeyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
