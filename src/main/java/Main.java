import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

/** A small command-line number guessing game. */
public class Main {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;

    public static void main(String[] args) {
        int secretNumber = ThreadLocalRandom.current().nextInt(MIN_NUMBER, MAX_NUMBER + 1);
        int attempts = 0;

        System.out.println("=== Number Guessing Game ===");
        System.out.printf("I'm thinking of a number from %d to %d.%n", MIN_NUMBER, MAX_NUMBER);

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("Your guess: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a whole number.");
                    scanner.next();
                    continue;
                }

                int guess = scanner.nextInt();
                if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                    System.out.printf("Choose a number between %d and %d.%n", MIN_NUMBER, MAX_NUMBER);
                    continue;
                }

                attempts++;
                if (guess == secretNumber) {
                    System.out.printf("Correct! You got it in %d %s.%n", attempts,
                            attempts == 1 ? "guess" : "guesses");
                    break;
                }

                System.out.println(guess < secretNumber ? "Too low. Try again." : "Too high. Try again.");
            }
        }
    }
}
