import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("ROCK,PAPER,SCISSORS GAME");
        System.out.println("=".repeat(50));

        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.println("Enter a choice: ");
        System.out.println("1.Rock");
        System.out.println("2.Paper");
        System.out.println("3.Scissors");
        System.out.println("Enter a Choice");
        int user = sc.nextInt();
        int computer = rnd.nextInt(3)+1;

        String[] choices = {"Rock", "Paper", "Scissors"};
        System.out.println("You chose: " + choices[user - 1]);
        System.out.println("Computer chose: " + choices[computer - 1]);


        if (user == computer) {
            System.out.println("It's a Tie!");
        } else if ((user == 1 && computer == 3) ||
                (user == 2 && computer == 1) ||
                (user == 3 && computer == 2)) {
            System.out.println("You Win!");
        } else {
            System.out.println("Computer Wins!");
        }

    }
}
