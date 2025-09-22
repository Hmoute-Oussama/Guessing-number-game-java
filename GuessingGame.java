import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    private static int gamesPlayed = 0;
    private static int bestScore = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        System.out.println("Welcome to the Advanced Guessing Number Game!");

        while (!exit) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Play Game");
            System.out.println("2. View Stats");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    playGame(scanner);
                    break;
                case "2":
                    showStats();
                    break;
                case "3":
                    exit = true;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    private static void playGame(Scanner scanner) {
        Random random = new Random();
        int min = 1;
        int max = 100;
        int maxAttempts = 10;
        int attempts = 0;
        boolean validRange = false;

        // Allow user to set range
        while (!validRange) {
            try {
                System.out.print("Enter minimum number (default 1): ");
                String minInput = scanner.nextLine();
                if (!minInput.isEmpty()) min = Integer.parseInt(minInput);

                System.out.print("Enter maximum number (default 100): ");
                String maxInput = scanner.nextLine();
                if (!maxInput.isEmpty()) max = Integer.parseInt(maxInput);

                if (min >= max) {
                    System.out.println("Minimum must be less than maximum.");
                } else {
                    validRange = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter integers.");
            }
        }

        int numberToGuess = random.nextInt(max - min + 1) + min;
        boolean hasGuessedCorrectly = false;
        System.out.println("\nI'm thinking of a number between " + min + " and " + max + ".");
        System.out.println("You have " + maxAttempts + " attempts.");

        while (attempts < maxAttempts && !hasGuessedCorrectly) {
            System.out.print("Enter your guess: ");
            String guessInput = scanner.nextLine();
            int guess;
            try {
                guess = Integer.parseInt(guessInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
                continue;
            }
            attempts++;

            if (guess < numberToGuess) {
                System.out.println("Too low!");
            } else if (guess > numberToGuess) {
                System.out.println("Too high!");
            } else {
                hasGuessedCorrectly = true;
                System.out.println("Correct! You guessed the number in " + attempts + " tries.");
                if (attempts < bestScore) {
                    bestScore = attempts;
                    System.out.println("New best score!");
                }
            }
        }
        if (!hasGuessedCorrectly) {
            System.out.println("Out of attempts! The number was: " + numberToGuess);
        }
        gamesPlayed++;
    }

    private static void showStats() {
        System.out.println("\nGame Statistics:");
        System.out.println("Games played: " + gamesPlayed);
        if (gamesPlayed > 0 && bestScore != Integer.MAX_VALUE) {
            System.out.println("Best score (fewest attempts): " + bestScore);
        } else {
            System.out.println("No games played yet.");
        }
    }
}
