import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;

        System.out.println("Welcome to the Multi-Player Number Guessing Game!");
        System.out.print("Enter number of players: ");
        int numPlayers = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String[] players = new String[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter name for Player " + (i + 1) + ": ");
            players[i] = scanner.nextLine();
        }

        while (playAgain) {
            int numberToGuess = random.nextInt(100) + 1;
            int maxAttempts = 5;
            boolean guessedCorrectly = false;
            String winner = null;

            System.out.println("\nI'm thinking of a number between 1 and 100.");
            System.out.println("Each player has " + maxAttempts + " attempts in total (rotating turns).");

            for (int attempt = 1; attempt <= maxAttempts && !guessedCorrectly; attempt++) {
                for (int i = 0; i < numPlayers && !guessedCorrectly; i++) {
                    System.out.print(players[i] + ", enter your guess: ");

                    // Validate input
                    while (!scanner.hasNextInt()) {
                        System.out.println("That's not a valid number. Try again.");
                        scanner.next();
                    }
                    int guess = scanner.nextInt();

                    if (guess < 1 || guess > 100) {
                        System.out.println("Your guess must be between 1 and 100.");
                    } else if (guess < numberToGuess) {
                        System.out.println("Too low!");
                    } else if (guess > numberToGuess) {
                        System.out.println("Too high!");
                    } else {
                        System.out.println("🎉 Congratulations " + players[i] + "! You guessed the number!");
                        guessedCorrectly = true;
                        winner = players[i];
                    }
                }
            }

            if (!guessedCorrectly) {
                System.out.println("Sorry! No one guessed it. The number was " + numberToGuess + ".");
            } else {
                System.out.println("Winner: " + winner);
            }

            System.out.print("Do you all want to play again? (yes/no): ");
            String response = scanner.next().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
