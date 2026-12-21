
import java.util.Scanner;
import java.util.Random;

public class tictactoe {

    static char[][] board = {
            { '1', '2', '3' },
            { '4', '5', '6' },
            { '7', '8', '9' }
    };

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static void displayBoard() {
        System.out.println();

        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | "
                    + board[i][1] + " | " + board[i][2]);

            if (i < 2) {
                System.out.println("---|---|---");
            }
        }
        System.out.println();
    }

    static boolean checkWinner(char player) {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == player &&
                    board[i][1] == player &&
                    board[i][2] == player) {
                return true;
            }

            if (board[0][i] == player &&
                    board[1][i] == player &&
                    board[2][i] == player) {
                return true;
            }
        }

        if (board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
                board[1][1] == player &&
                board[2][0] == player) {
            return true;
        }

        return false;
    }

    static void computerMove() {

        int row, col;

        do {
            int move = random.nextInt(9) + 1;

            row = (move - 1) / 3;
            col = (move - 1) % 3;

        } while (board[row][col] == 'X' ||
                board[row][col] == 'O');

        board[row][col] = 'O';

        System.out.println("Computer selected position: "
                + (row * 3 + col + 1));
    }

    public static void main(String[] args) {

        System.out.println("===== TIC TAC TOE =====");
        System.out.println("Player 1 = X");
        System.out.println("Computer = O");

        for (int turn = 0; turn < 9; turn++) {

            displayBoard();

            // Player turn
            if (turn % 2 == 0) {

                System.out.print("Enter your position (1-9): ");
                int move = sc.nextInt();

                if (move < 1 || move > 9) {
                    System.out.println("Invalid position!");
                    turn--;
                    continue;
                }

                int row = (move - 1) / 3;
                int col = (move - 1) % 3;

                if (board[row][col] == 'X' ||
                        board[row][col] == 'O') {
                    System.out.println("Position already occupied!");
                    turn--;
                    continue;
                }

                board[row][col] = 'X';

                if (checkWinner('X')) {
                    displayBoard();
                    System.out.println("Congratulations! You win!");
                    return;
                }

            } else {

                // Computer turn
                computerMove();

                if (checkWinner('O')) {
                    displayBoard();
                    System.out.println("Computer wins!");
                    return;
                }
            }
        }

        displayBoard();
        System.out.println("Match Draw!");

        sc.close();
    }
}
