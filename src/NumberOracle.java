import java.util.Random;
import java.util.Scanner;

public class NumberOracle {

    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int number = random.nextInt(1, 101);
        int guess;
        int attempts = 0;

        System.out.print("""
                *****************************
                        Number Oracle
                *****************************

                Welcome to Number Oracle!

                I'm thinking of a number between 1 and 100
                Can you guess what it is?

                """);

        System.out.print("Guess: ");
        guess = scanner.nextInt();

        while (guess != number) {

            attempts++;

            if (guess > number) {

                System.out.println(guess + " it too high, try again!");

            } else {

                System.out.println(guess + " it too low, try again!");

            }

            System.out.print("Guess: ");
            guess = scanner.nextInt();

        }

        System.out.println("\n" + guess + " is correct! it took you " + attempts + " attempts.");

        scanner.close();

    }

}
