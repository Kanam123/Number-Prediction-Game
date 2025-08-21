import java.util.Random;
import java.util.Scanner;

public class NumberPredictionGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain;

        do {
            playGame(sc);
            System.out.print("Do you want to play again? (yes/no): ");
            String choice = sc.next().toLowerCase();
            playAgain = choice.equals("yes");
        } while (playAgain);

        System.out.println("Thank you for playing! Goodbye!");
        sc.close();
    }

    public static void playGame(Scanner sc) {
        Random rand = new Random();

        // Select difficulty
        System.out.println("\nChoose Difficulty Level:");
        System.out.println("1. Easy (1-50)");
        System.out.println("2. Medium (1-100)");
        System.out.println("3. Hard (1-200)");
        System.out.print("Enter choice: ");
        int level = sc.nextInt();

        int maxRange = 100;
        if (level == 1) maxRange = 50;
        else if (level == 2) maxRange = 100;
        else if (level == 3) maxRange = 200;

        int numberToGuess = rand.nextInt(maxRange) + 1;
        int attempts = 0;
        int guess;
        int maxAttempts = 10; // optional: limit attempts

        System.out.println("I have chosen a number between 1 and " + maxRange + ". Try to guess it!");

        while (true) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess > numberToGuess) {
                System.out.println("Too high!");
            } else if (guess < numberToGuess) {
                System.out.println("Too low!");
            } else {
                System.out.println("Correct! You guessed it in " + attempts + " attempts.");
                break;
            }

            if (attempts >= maxAttempts) {
                System.out.println("Sorry! You've reached the max attempts. The number was: " + numberToGuess);
                break;
            }
        }
    }
}

