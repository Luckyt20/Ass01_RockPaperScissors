import java.util.Scanner;
public class Main {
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
        }
;;
        }
    }
}
