package util;

import java.util.Locale;
import java.util.Scanner;

public class InputHelper {

    private final Scanner scanner = new Scanner(System.in);

    // reads a line of text that is not empty
    public String readLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                // the input was closed (for example Ctrl+D), so the program ends politely
                System.out.println();
                System.out.println("Input was closed. Goodbye!");
                System.exit(0);
            }
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Please type something and press Enter.");
        }
    }

    // reads a whole number between min and max, for example a menu option
    public int readChoice(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int number = Integer.parseInt(line);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // not a number, the message below is shown
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    // reads a yes or no answer
    public boolean readYesNo(String prompt) {
        while (true) {
            String answer = readLine(prompt + " (y/n): ").toLowerCase(Locale.ROOT);
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please type y for yes or n for no.");
        }
    }

    public double readAmount(String prompt) {
        while (true) {
            // a comma is also accepted, for example 50,5
            String line = readLine(prompt).replace(",", ".").replace("$", "");
            try {
                double amount = Double.parseDouble(line);
                if (amount > 0 && amount < 1_000_000) {
                    return amount;
                }
            } catch (NumberFormatException e) {
                // not a number, the message below is shown
            }
            System.out.println("Please enter a valid amount, for example 50 or 50.50.");
        }
    }
}