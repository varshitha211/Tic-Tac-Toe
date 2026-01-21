import java.util.Scanner;

public class Game {
    private Board board;
    private Player player1;
    private Player player2;
    private Scanner scanner;

    public Game() {
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Welcome to Tic Tac Toe ===");
        System.out.println("Enter moves as: row column (example: 0 1)\n");

        System.out.print("Enter Player 1 name (X): ");
        player1 = new Player(scanner.nextLine(), 'X');

        System.out.print("Enter Player 2 name (O): ");
        player2 = new Player(scanner.nextLine(), 'O');

        boolean playAgain;
        do {
            board = new Board();
            playGame();
            playAgain = askPlayAgain();
        } while (playAgain);
    }

    private void playGame() {
        Player currentPlayer = player1;

        while (true) {
            board.displayBoard();
            System.out.println(currentPlayer.getName() + "'s turn (" + currentPlayer.getSymbol() + ")");

            int row, col;
            while (true) {
                System.out.print("Enter row and column: ");
                row = scanner.nextInt();
                col = scanner.nextInt();

                if (board.placeMove(row, col, currentPlayer.getSymbol())) {
                    break;
                } else {
                    System.out.println("Invalid move. Try again.");
                }
            }

            if (board.checkWin(currentPlayer.getSymbol())) {
                board.displayBoard();
                System.out.println("🎉 " + currentPlayer.getName() + " wins!");
                break;
            }

            if (board.isFull()) {
                board.displayBoard();
                System.out.println("It's a draw!");
                break;
            }

            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
    }

    private boolean askPlayAgain() {
        System.out.print("Do you want to play again? (yes/no): ");
        scanner.nextLine(); // consume newline
        String choice = scanner.nextLine();
        return choice.equalsIgnoreCase("yes");
    }
}
