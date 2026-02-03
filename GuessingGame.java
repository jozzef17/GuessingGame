import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {

        Random rand = new Random();

        int target = rand.nextInt(100) + 1;  // 1 to 100
        int guess = 0;
        int attempts = 0;

        System.out.println("🎯 Welcome to Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");

        try (Scanner sc = new Scanner(System.in)) {
            while (guess != target) {

                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess < target) {
                    System.out.println("Too low! Try again.");
                } else if (guess > target) {
                    System.out.println("Too high! Try again.");
                } else {
                    System.out.println("🔥 Correct! You guessed in " + attempts + " attempts.");
                }
            }
        }
    }
}
