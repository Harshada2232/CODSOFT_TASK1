import java.util.Scanner;
import java.util.Random;

public class Numbergame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        char playAgain;

        System.out.println(" Welcome to Number Guessing Game!");

        do {
            int number = rand.nextInt(100) + 1; 
            int guess;
            int attempts = 0;
            int maxAttempts = 5;
            boolean isGuessed = false;

            System.out.println("\nGuess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess < number) {
                    System.out.println(" Too low!");
                } else if (guess > number) {
                    System.out.println(" Too high!");
                } else {
                    System.out.println(" Correct! You guessed it in " + attempts + " attempts.");
                    isGuessed = true;
                    break;
                }
            }

            if (!isGuessed) {
                System.out.println(" Game Over! The correct number was: " + number);
            }

            System.out.print("\nDo you want to play again? (y/n): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        System.out.println(" Thanks for playing!");
        sc.close();
    }
}