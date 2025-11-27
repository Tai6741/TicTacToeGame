import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner playerInput = new Scanner(System.in);
        boolean gameOver = false;
        int turnCounter = 0;
        System.out.println("Welcome to the Tic-Tac-toe game!\nPlease enter your choice: ");
        String[][] board = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"},
        };
        while (!gameOver && turnCounter < 9) {
            for (int i = 0; i < 3; i++){
                for (int j = 0; j < 3; j++){
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }
            if (turnCounter % 2 == 0) {
                System.out.println("It is currently X's turn");
                turnCounter = placement(playerInput, board, "X", turnCounter);
                if (turnCounter > 4) {
                    gameOver = WinDetector(board, turnCounter, "X");
                }
            } else {
                System.out.println("It is currently O's turn");
                turnCounter = placement(playerInput, board, "O", turnCounter);
                if (turnCounter > 4) {
                    gameOver = WinDetector(board, turnCounter, "O");
                }
            }
        }
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static int placement(Scanner playerInput, String[][] board, String Player, int turnCounter) {
        String placement = playerInput.nextLine();
        switch (placement) {
            case "1":
                turnCounter = Checker(board, Player, 0, 0, turnCounter);
                break;
            case "2":
                turnCounter = Checker(board, Player, 0, 1, turnCounter);
                break;
            case "3":
                turnCounter = Checker(board, Player, 0, 2, turnCounter);
                break;
            case "4":
                turnCounter = Checker(board, Player, 1, 0, turnCounter);
                break;
            case "5":
                turnCounter = Checker(board, Player, 1, 1, turnCounter);
                break;
            case "6":
                turnCounter = Checker(board, Player, 1, 2, turnCounter);
                break;
            case "7":
                turnCounter = Checker(board, Player, 2, 0, turnCounter);
                break;
            case "8":
                turnCounter = Checker(board, Player, 2, 1, turnCounter);
                break;
            case "9":
                turnCounter = Checker(board, Player, 2, 2, turnCounter);
                break;
            default:
                System.out.println("Has to be 1-9");
        }
        return turnCounter;
    }
    public static int Checker(String[][] board, String Player, int X, int Y, int turnCounter) {
        if (!board[X][Y].equals("X") && !board[X][Y].equals("O")) {
            board[X][Y] = Player;
            turnCounter++;
        } else {
            System.out.println("Incorrect input");
        }
        return turnCounter;
    }
    public static boolean WinDetector(String[][] board, int turnCounter, String Player) {
        if ((board[0][0].equals(Player) && board[0][1].equals(Player) && board[0][2].equals(Player)) ||
                (board[1][0].equals(Player) && board[1][1].equals(Player) && board[1][2].equals(Player)) ||
                (board[2][0].equals(Player) && board[2][1].equals(Player) && board[2][2].equals(Player)) ||
                (board[0][0].equals(Player) && board[1][0].equals(Player) && board[2][0].equals(Player)) ||
                (board[0][1].equals(Player) && board[1][1].equals(Player) && board[2][1].equals(Player)) ||
                (board[0][2].equals(Player) && board[1][2].equals(Player) && board[2][2].equals(Player)) ||
                (board[0][0].equals(Player) && board[1][1].equals(Player) && board[2][2].equals(Player)) ||
                (board[2][0].equals(Player) && board[1][1].equals(Player) && board[0][2].equals(Player))) {
            System.out.printf("%s won the game!\n", Player);
            return true;
        } else if (turnCounter == 9) {
            System.out.println("No one won the game!");
            return true;
        }
        return false;
    }
}
