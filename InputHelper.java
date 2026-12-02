import java.util.Scanner;

// INPUT HELPER: reads and validates what the user types (Exception Handling)
public class InputHelper {


    public static int readInt(Scanner input, String prompt, int min, int max) {

        while (true) {

            System.out.print(prompt);
            String value = input.nextLine();

            try {
                int number = Integer.parseInt(value.trim());

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println("Please enter a number from " + min + " to " + max + ".");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    public static double readDouble(Scanner input, String prompt, double min) {

        while (true) {

            System.out.print(prompt);
            String value = input.nextLine();

            try {
                double number = Double.parseDouble(value.trim());

                if (Double.isFinite(number) && number >= min) {
                    return number;
                }

                System.out.println("Please enter an amount of at least " + min + ".");

            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Example: 99.50");
            }
        }
    }

    public static String readText(Scanner input, String prompt) {

        while (true) {

            System.out.print(prompt);
            String value = input.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty.");
        }
    }

    // Reads a password without showing the typed characters.
    // Falls back to normal input when no real console is available
    // (for example when run from some IDE "Run" buttons).
    public static String readPassword(Scanner input, String prompt) {

        java.io.Console console = System.console();

        while (true) {

            String value;

            if (console != null) {
                char[] typed = console.readPassword(prompt);
                value = (typed == null) ? "" : new String(typed).trim();
                if (typed != null) {
                    java.util.Arrays.fill(typed, ' ');   // clear it from memory
                }
            } else {
                System.out.print(prompt);
                value = input.nextLine().trim();
            }

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty.");
        }
    }
}
