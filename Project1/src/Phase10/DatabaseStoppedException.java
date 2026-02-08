package Phase10;

public class DatabaseStoppedException extends RuntimeException {
    public DatabaseStoppedException(String msg) {
        super(msg);
    }
}
