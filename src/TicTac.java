import java.util.Scanner;

public class TicTac {

    private static String[][] board = new String[3][3];

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String player1 = "X";
        String player2 = "O";

        boolean playAgain = true;

        System.out.println("Welcome to Tic-Tac-Toe!");

        while (playAgain) {

            clearBoard();
            displayBoard();

            String currentPlayer = player1;
            boolean gameOver = false;

            while (!gameOver) {

                System.out.println("\nPlayer " + (currentPlayer.equals("X") ? "1" : "2") + ":");

                // Get valid row
                int row = InputHelper.getRangedInt(scan, "Enter your move row [1 - 3]", 1, 3);
                row -= 1; // shift to 0 index

                // Get valid col
                int col = InputHelper.getRangedInt(scan, "Enter your move col [1 - 3]", 1, 3);
                col -= 1;

                // Check if move is valid
                while (!isValidMove(row, col)) {
                    System.out.println("That spot is taken. Try again.");

                    row = InputHelper.getRangedInt(scan, "Enter your move row [1 - 3]", 1, 3) - 1;
                    col = InputHelper.getRangedInt(scan, "Enter your move col [1 - 3]", 1, 3) - 1;
                }

                // Make move
                board[row][col] = currentPlayer;
                displayBoard();

                // Check win or tie
                if (isWin(currentPlayer)) {
                    System.out.println("\nPlayer " + (currentPlayer.equals("X") ? "1" : "2") + " wins!");
                    gameOver = true;
                } else if (isTie(player1, player2)) {
                    System.out.println("\nIt's a tie!");
                    gameOver = true;
                } else {
                    // Switch player
                    currentPlayer = currentPlayer.equals("X") ? "O" : "X";
                }
            }

            // Ask if they want to play again
            scan.nextLine(); // clear leftover newline
            String again = InputHelper.getYNConfirm(scan, "Would you like to play again? [Y/N]");
            if (again.equalsIgnoreCase("N")) {
                playAgain = false;
            }
        }

        System.out.println("Thanks for playing!");
        scan.close();
    }

    // -----------------------------------------------------
    // HELPER METHODS
    // -----------------------------------------------------

    private static void clearBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = "-";
            }
        }
    }

    private static void displayBoard() {
        System.out.println();
        for (int r = 0; r < 3; r++) {
            System.out.println(board[r][0] + " " + board[r][1] + " " + board[r][2]);
        }
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals("-");
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < 3; r++) {
            if (board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < 3; c++) {
            if (board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String player) {
        return (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player))
                ||
                (board[0][2].equals(player) &&
                        board[1][1].equals(player) &&
                        board[2][0].equals(player));
    }

    private static boolean isTie(String p1, String p2) {
        // If any space is "-", no tie
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c].equals("-")) {
                    return false;
                }
            }
        }

        // If board full & no win → tie
        return !isWin(p1) && !isWin(p2);
    }
}

