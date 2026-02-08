package Phase1;

public class CommandParser {

    public static Command parse(String input) throws InvalidCommandException {

        if (input == null || input.trim().isEmpty()) {
            throw new InvalidCommandException("Empty command");
        }

        String[] tokens = input.trim().split("\\s+");

        CommandType type;
        try {
            type = CommandType.valueOf(tokens[0].toUpperCase());
        } catch (Exception e) {
            throw new InvalidCommandException("Invalid command name");
        }

        if (tokens.length < 2) {
            throw new InvalidCommandException("Key is missing");
        }

        int key;
        try {
            key = Integer.parseInt(tokens[1]);
        } catch (NumberFormatException e) {
            throw new InvalidCommandException("Key must be an integer");
        }

        String value = null;
        Long ttl = null;

        if (type == CommandType.SET) {

            if (tokens.length < 3) {
                throw new InvalidCommandException("SET command requires a value");
            }

            value = tokens[2];

            if (tokens.length == 4) {
                try {
                    ttl = Long.parseLong(tokens[3]);
                    if (ttl <= 0) {
                        throw new InvalidCommandException("TTL must be positive");
                    }
                } catch (NumberFormatException e) {
                    throw new InvalidCommandException("Invalid TTL value");
                }
            }
        }

        return new Command(type, key, value, ttl);
    }
}
