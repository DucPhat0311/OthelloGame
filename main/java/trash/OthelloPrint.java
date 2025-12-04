package trash;

import model.Board;
import model.Move;

import java.util.List;

import static model.Board.BLACK;
import static model.Board.WHITE;

public class OthelloPrint {
    public static void printBoard(Board board) {
        int[][] b = board.getBoard();

        System.out.print("   ");
        for (int j = 0; j < 8; j++) {
            System.out.print(j + " ");
        }
        System.out.println();

        for (int i = 0; i < 8; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < 8; j++) {
                if (b[i][j] == BLACK) System.out.print("X ");
                else if (b[i][j] == WHITE) System.out.print("O ");
                else System.out.print(". ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void printBoardWithValidMoves(Board board, int player) {
        List<Move> validMoves = board.getValidMoves(player);
        int[][] b = board.getBoard();

        char[][] display = new char[8][8];

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (b[i][j] == BLACK) display[i][j] = 'X';
                else if (b[i][j] == WHITE) display[i][j] = 'O';
                else display[i][j] = '.';
            }
        }

        for (Move m : validMoves) {
            display[m.x][m.y] = '*';
        }

        // In tiêu đề cột (ngang)
        System.out.print("   ");
        for (int j = 0; j < 8; j++) {
            System.out.print(j + " ");
        }
        System.out.println();

        // In từng hàng (dọc)
        for (int i = 0; i < 8; i++) {
            System.out.print(i + "  "); // in số hàng
            for (int j = 0; j < 8; j++) {
                System.out.print(display[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printCurrentBoard(Board board, int player) {
        int[][] b = board.getBoard();
        char[][] display = new char[8][8];

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (b[i][j] == BLACK) display[i][j] = 'X';
                else if (b[i][j] == WHITE) display[i][j] = 'O';
                else display[i][j] = '.';
            }
        }

        System.out.print("   ");
        for (int j = 0; j < 8; j++) {
            System.out.print(j + " ");
        }
        System.out.println();

        for (int i = 0; i < 8; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < 8; j++) {
                System.out.print(display[i][j] + " ");
            }
            System.out.println();
        }
    }
}
