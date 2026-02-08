package Phase6;

public class Main {

    public static void main(String[] args) {

        InMemoryDB<String> db = new InMemoryDB<>();

        Thread t1 = new Thread(new CommandExecutor(db), "T1");
        Thread t2 = new Thread(new CommandExecutor(db), "T2");
        Thread t3 = new Thread(new CommandExecutor(db), "T3");

        t1.start();
        t2.start();
        t3.start();
    }
}
