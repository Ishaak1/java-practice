import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Random random = new Random();

        String[] rps = {"Rock", "Paper", "Scissors"};
        int cpu = random.nextInt(1, 4);
        int choice;
        String playerChoice;
        String cpuChoice;
        String winner = "Player";

        System.out.print("ROCK(1) PAPER(2) or SCISSORS(3) - shoot: ");
        choice = scanner.nextInt();
        playerChoice = rps[choice - 1];
        cpuChoice = rps[cpu - 1];
        double cpuSpace = (10.0 - cpuChoice.length() )/ 2;
        double playerSpace = (10.0 - playerChoice.length() )/ 2;

        rpsDisplay(playerChoice, cpuChoice,  cpuSpace, playerSpace);

        if (choice == 1 && cpu == 3) {

            System.out.println("ROCK beats SCISSORS");
            winner = "Player";

        } else if (choice == 2 && cpu == 1) {

            System.out.println("PAPER beats ROCK");
            winner = "Player";

        } else if (choice == 3 && cpu == 2) {

            System.out.println("SCISSORS beats PAPER");
            winner = "Player";

        } else if (cpu == 1 && choice == 3) {

            System.out.println("ROCK beats SCISSORS");
            winner = "Computer";

        } else if (cpu == 2 && choice == 1) {

            System.out.println("PAPER beats ROCK");
            winner = "Computer";

        } else if (cpu == 3 && choice == 2) {

            System.out.println("SCISSORS beats PAPER");
            winner = "Computer";

        }

        if  (cpu == choice) {

            System.out.println("IT'S A TIE!!");

        } else {

            System.out.println("The winner is " + winner);

        }

        scanner.close();

    }

    static void rpsDisplay(String playerChoice, String cpuChoice, double cpuSpace, double playerSpace) {

        System.out.printf("""
                ~~~~~~~~~~~~    ~~~~~~~~~~~~
                | Computer |    |  Player  |
                ~~~~~~~~~~~~ vs ~~~~~~~~~~~~
                |%s%s%s|    |%s%s%s|
                ~~~~~~~~~~~~    ~~~~~~~~~~~~
                """, " ".repeat((int) Math.floor(cpuSpace)), cpuChoice, " ".repeat((int) Math.ceil(cpuSpace)), " ".repeat((int) Math.floor(playerSpace)), playerChoice, " ".repeat((int) Math.ceil(playerSpace)));

    }

}
