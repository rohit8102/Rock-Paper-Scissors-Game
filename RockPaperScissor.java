import java.util.Random;
import java.util.Scanner;
class RockPaperScissor {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int defaultwin = 0, match = 0, Computerwin = 0;
        System.out.println("\t \t \t Rock Paper Scissor Game!");
        System.out.println("=======================================================================");
        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();
        System.out.println("Welcome " + name + " to Rock Paper Scissor Game");
        System.out.println("Rules: \n\tRock beats Scissor\n\tScissor beats Paper\n\tPaper beats Rock");
        System.out.println("Let's start the game!");
        System.out.println("You will be playing against the computer.\nEnter your move when prompted.");
        Random random = new Random();
        String[] rps = {"Rock", "Paper", "Scissor"};
        String playGame;
        do {
            System.out.println("=======================================================================");
            System.out.print("Enter your move (Rock, Paper, Scissor): ");
            String move = sc.nextLine();
            int computerMove = random.nextInt(rps.length);
            String computerChoice = rps[computerMove];
            System.out.println("Computer chose: " + computerChoice);

            if (move.equalsIgnoreCase(computerChoice)) {
                System.out.println("It's a tie!");
            } else if ((move.equalsIgnoreCase("Rock") && computerChoice.equalsIgnoreCase("Scissor")) ||
                    (move.equalsIgnoreCase("Paper") && computerChoice.equalsIgnoreCase("Rock")) ||
                    (move.equalsIgnoreCase("Scissor") && computerChoice.equalsIgnoreCase("Paper"))) {
                System.out.println(name + " wins!");
                defaultwin++;
                System.out.println(name + "'s Total wins: " + defaultwin);
            } else {
                System.out.println("Computer wins!");
                Computerwin++;
                System.out.println("Computer's Total wins: " + Computerwin);
            }

            match++;
            System.out.println("Total matches played: " + match);
            System.out.print("Do you want to play again? (y/n): ");
            playGame = sc.nextLine();
        } while (playGame.equalsIgnoreCase("y"));
        System.out.println("=======================================================================");
        System.out.println("Total matches played: " + match + "\n"
        + name + "'s Total wins: " + defaultwin + "\n"
        + "Computer's Total wins: " + Computerwin);
        sc.close();
    }
}