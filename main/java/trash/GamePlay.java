package trash;

import model.Board;
import model.Move;
import model.Player;

public class GamePlay {
    private Board board;
    private Player player1, player2;

    public GamePlay(Player p1, Player p2) {
        this.board = new Board();
        this.player1 = p1;
        this.player2 = p2;
    }

    // gia lap
    public void playGame() {
        int current = Board.BLACK;
        Player currentPlayer;
        while (!board.getValidMoves(Board.BLACK).isEmpty() || !board.getValidMoves(Board.WHITE).isEmpty()) {
            currentPlayer = current == player1.getColor() ? player1 : player2;
            Move move = currentPlayer.getMove(board);
            if (move != null && board.isValidMove(move.x, move.y, current)) {
                board.makeMove(move, current);
                System.out.println((current == Board.BLACK ? "X" : "O") + " đi: " + move);
                OthelloPrint.printBoardWithValidMoves(board, -current);
            }
            current = -current;
        }
        System.out.println("Game Over!");
    }

}

