package challenges.java_07;

import java.util.Scanner;

public class GuessTheNumber {
    private static final int MAX_NUMBER = 20;
    private static final int MAX_ATTEMPTS = 3;

    public static void main(String[] args) {
        int secretNumber = (int) (Math.random() * MAX_NUMBER) + 1;

        Scanner scanner = new Scanner(System.in);
        play(scanner, secretNumber);
        scanner.close();
    }

    static void play(Scanner scanner, int secretNumber) {
        int attempts = 0;

        while (attempts < MAX_ATTEMPTS) {
            System.out.println("Guess a number from 1 to " + MAX_NUMBER + ":");

            if (!scanner.hasNext()) {
                return;
            }

            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Enter a whole number.");
                continue;
            }

            int guess = scanner.nextInt();

            if (guess < 1 || guess > MAX_NUMBER) {
                System.out.println("Enter a number from 1 to " + MAX_NUMBER + ".");
                continue;
            }

            attempts++;

            if (guess == secretNumber) {
                System.out.println("Correct! You guessed it on attempt " + attempts + ".");
                return;
            }

            if (guess < secretNumber) {
                System.out.println("The secret number is higher.");
            } else {
                System.out.println("The secret number is lower.");
            }

            System.out.println("Attempts remaining: " + (MAX_ATTEMPTS - attempts));
        }

        System.out.println("Out of attempts. The secret number was " + secretNumber + ".");
    }
}
