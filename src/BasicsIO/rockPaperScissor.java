package BasicsIO;

import java.util.Random;
import java.util.Scanner;

public class rockPaperScissor {
    static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        String[] Choice = {"rock","paper","scissor"};
        boolean Play = true;
        int point = 0;
        int round = 0;
        while (Play) {
            System.out.print("Enter your choice(Rock, Paper, Scissor)(Q to quit): ");
            String userChoice = scanner.nextLine().trim();

            String computerChoice = Choice[random.nextInt(Choice.length)];
            System.out.println("Computer chooses: "+computerChoice);
            round++;

            if (!userChoice.equalsIgnoreCase("Paper") && !userChoice.equalsIgnoreCase("Rock") && !userChoice.equalsIgnoreCase("Scissor")  && !userChoice.equalsIgnoreCase("Q")) {
                System.out.println("Invalid choice.");
            } else if (userChoice.equalsIgnoreCase(computerChoice)) {
                System.out.println("Its a Tie");
            } else if (userChoice.equalsIgnoreCase("Rock") && computerChoice.equalsIgnoreCase("paper")) {
                System.out.println("You Lose");
            } else if (userChoice.equalsIgnoreCase("Paper") && computerChoice.equalsIgnoreCase("scissor")) {
                System.out.println("You Lose");
            } else if (userChoice.equalsIgnoreCase("scissors") && computerChoice.equalsIgnoreCase("Rock")) {
                System.out.println("You Lose");
            } else if (userChoice.equalsIgnoreCase("Paper") && computerChoice.equalsIgnoreCase("Rock")) {
                System.out.println("You Won");
                point++;
            } else if (userChoice.equalsIgnoreCase("Scissor") && computerChoice.equalsIgnoreCase("Paper")) {
                System.out.println("You Won");
                point++;
            } else if (userChoice.equalsIgnoreCase("Rock") && computerChoice.equalsIgnoreCase("scissor")) {
                System.out.println("You Won");
                point++;
            }
            else {
                Play = false;}

        }
        System.out.println("You Score: "+point);
        System.out.println("Your Round: "+round);
    }
}
