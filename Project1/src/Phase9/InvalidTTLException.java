package Phase9;

public class InvalidTTLException extends RuntimeException {
    public InvalidTTLException(long ttl) {
        super("Invalid TTL value: " + ttl);
    }
}
