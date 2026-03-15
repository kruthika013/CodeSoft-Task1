import java.util.Random;
import java.util.Scanner;

public class Numbergame {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;
        String playAgain;

        do {
            int number = rand.nextInt(100) + 1; // random number between 1-100
            int guess;
            int attempts = 0;
            int maxAttempts = 5;

            System.out.println("Guess the number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");
                guess = in.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("Correct! You guessed it in " + attempts + " attempts.");
                    score++;
                    break;
                } 
                else if (guess < number) {
                    System.out.println("Too low!");
                } 
                else {
                    System.out.println("Too high!");
                }

                if (attempts == maxAttempts) {
                    System.out.println("Out of attempts! The number was: " + number);
                }
            }

            System.out.println("Your current score: " + score);

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = in.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Game Over. Final Score: " + score);
        in.close();
    }
}
