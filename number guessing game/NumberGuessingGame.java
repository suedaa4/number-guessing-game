import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int num = random.nextInt(100) + 1;
        int guess;
        int attempts = 3;

        System.out.println("I have chosen a number between 1 and 100.");
        System.out.println("You have only 3 attempts to guess it :)");

        while (attempts > 0) {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess > num) {
                System.out.println("Too high! Try again.");
            } else if (guess < num) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Congrats <3 you guessed the number!");
                break;
            }

            attempts--;
            if (attempts > 0) {
                System.out.print("Attempts left: " + attempts + "\n");
            } else {
                System.out.print("No attempts left! The number was: " + num);
            }
        }

        scanner.close();

    }

}
