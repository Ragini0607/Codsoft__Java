package TASK__1;

import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalRoundsWon = 0;
        int roundNumber = 0;
        final int MAX_ATTEMPTS = 8; 

        System.out.println("🎯 Welcome to the Number Guessing Game!");

        boolean playAgain = true;
        while (playAgain) {
            roundNumber++;
            int target = rand.nextInt(100) + 1; // random number 1–100
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nRound " + roundNumber + ": Guess a number between 1 and 100.");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts.");

            while (attempts < MAX_ATTEMPTS) {
                System.out.print("Enter your guess: ");
                // Validate integer input
                while (!sc.hasNextInt()) {
                    System.out.print("Please enter a valid number: ");
                    sc.next(); // discard invalid input
                }
                int guess = sc.nextInt();
                attempts++;

                if (guess == target) {
                    System.out.println("✅ Correct! You guessed it in " + attempts + " attempts.");
                    guessedCorrectly = true;
                    totalRoundsWon++;
                    break;
                } else if (guess < target) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ Out of attempts! The number was: " + target);
            }

            // Ask user to play another round
            System.out.print("Do you want to play another round? (yes/no): ");
            sc.nextLine(); 
            String response = sc.nextLine().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }

        System.out.println("\n🏆 Game Over!");
        System.out.println("Rounds played: " + roundNumber);
        System.out.println("Rounds won: " + totalRoundsWon);
        System.out.println("Thanks for playing!");
        sc.close();
    }
}
