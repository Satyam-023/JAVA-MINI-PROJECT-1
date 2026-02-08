package Phase1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                String input = sc.nextLine();
                Command command = CommandParser.parse(input);
                System.out.println(command);
            } catch (InvalidCommandException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
