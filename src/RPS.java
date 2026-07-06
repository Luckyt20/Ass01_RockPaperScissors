import java.util.Scanner;

public class RPS {
    public static void main(String[] args) {
        while (true) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("player1 enter your move (r, p, s): ");
            String playerMove = scanner.nextLine();
            if ("r".equals(playerMove)) {
                System.out.println("");
            } else if ("p".equals(playerMove)) {
                System.out.println("");
            } else if ("s".equals(playerMove)) {
                System.out.println("");
            } else {
                System.out.println("Invalid move. Please try again.");
            }
            System.out.println("player2 enter your move (r, p, s): ");
            String player2Move = scanner.nextLine();
            if ("r".equals(player2Move)) {
                System.out.println("");
            } else if ("p".equals(player2Move)) {
                System.out.println("");
            } else if ("s".equals(player2Move)) {
                System.out.println("");
            } else {
                System.out.println("Invalid move. Please try again.");
            }
            if (playerMove.equals(player2Move)) {
                System.out.println("It's a tie!");
            } else if ((playerMove.equals("r") && player2Move.equals("s")) ||
                       (playerMove.equals("p") && player2Move.equals("r")) ||
                       (playerMove.equals("s") && player2Move.equals("p"))) {
                System.out.println("Player 1 wins!");
            } else {
                System.out.println("Player 2 wins!");
            }

            System.out.println("Do you want to play again? (y/n): ");
            String playAgain = scanner.nextLine();
            if (!"y".equalsIgnoreCase(playAgain)) {
                break;

            }

        }
    }
}

