package Phase10;

public class KeyNotFoundException extends RuntimeException {
    public KeyNotFoundException(Integer key) {
        super("Key not found: " + key);
    }
}
