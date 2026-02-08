package Phase10;

public class InvalidTTLException extends RuntimeException {
    public InvalidTTLException(long ttl) {
        super("Invalid TTL: " + ttl);
    }
}
