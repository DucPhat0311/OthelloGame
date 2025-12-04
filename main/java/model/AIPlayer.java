package model;

import java.util.List;
import static model.Board.BLACK;
import static model.Board.WHITE;

public class AIPlayer extends Player {
    private int depth;

    public AIPlayer(int color, int depth) {
        super(color);
        this.depth = depth;
    }

    @Override
    public Move getMove(Board board) {
        return findBestMove(board, color, depth);
    }

    private Move findBestMove(Board board, int player, int depth) {
        int bestValue = Integer.MIN_VALUE;
        Move bestMove = null;

        List<Move> moves = board.getValidMoves(player);
        if (moves.isEmpty()) return null;

        for (Move move : moves) {
            Board clone = board.clone();
            clone.makeMove(move, player);

            int value = minimax(clone, -player, depth - 1, Integer.MIN_VALUE, Integer.MAX_VALUE, player);

            if (value > bestValue) {
                bestValue = value;
                bestMove = move;
            }
        }
        return bestMove;
    }

    private int minimax(Board board, int player, int depth, int alpha, int beta, int rootPlayer) {
        if (depth == 0 || (board.getValidMoves(BLACK).isEmpty() && board.getValidMoves(WHITE).isEmpty())) {
            return heuristic(rootPlayer, board);
        }

        List<Move> moves = board.getValidMoves(player);
        if (moves.isEmpty()) return minimax(board, -player, depth, alpha, beta, rootPlayer);

        if (player == BLACK) {
            int maxEval = Integer.MIN_VALUE;
            for (Move m : moves) {
                Board clone = board.clone();
                clone.makeMove(m, player);
                int eval = minimax(clone, -player, depth - 1, alpha, beta, rootPlayer);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);
                if (beta <= alpha) break;
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (Move m : moves) {
                Board clone = board.clone();
                clone.makeMove(m, player);
                int eval = minimax(clone, -player, depth - 1, alpha, beta, rootPlayer);
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);
                if (beta <= alpha) break;
            }
            return minEval;
        }
    }

    private int heuristic(int player, Board board) {
        int opponent = -player;
        int cornerScore = 60 * (countCorners(board, player) - countCorners(board, opponent));
        int mobilityScore = 50 * (board.getValidMoves(player).size() - board.getValidMoves(opponent).size());
        int discScore = 30 * (countDiscs(board, player) - countDiscs(board, opponent));
        int edgeScore = 20 * (countEdges(board, player) - countEdges(board, opponent));
        int xSquareScore = -50 * (countXSquares(board, player) - countXSquares(board, opponent));

        return cornerScore + mobilityScore + discScore + edgeScore + xSquareScore;
    }

    private int countCorners(Board board, int player) {
        int[][] b = board.getBoard();
        int count = 0;
        int[][] corners = {{0,0},{0,7},{7,0},{7,7}};
        for (int[] c : corners) if (b[c[0]][c[1]] == player) count++;
        return count;
    }

    private int countEdges(Board board, int player) {
        int[][] b = board.getBoard();
        int count = 0;
        for (int i = 1; i < 7; i++) {
            if (b[0][i] == player) count++;
            if (b[7][i] == player) count++;
            if (b[i][0] == player) count++;
            if (b[i][7] == player) count++;
        }
        return count;
    }

    private int countDiscs(Board board, int player) {
        int[][] b = board.getBoard();
        int count = 0;
        for (int i=0;i<8;i++) for (int j=0;j<8;j++) if (b[i][j]==player) count++;
        return count;
    }

    private int countXSquares(Board board, int player) {
        int[][] b = board.getBoard();
        int count = 0;
        int[][] xSquares = {{1,1},{1,6},{6,1},{6,6}};
        for (int[] x : xSquares) if (b[x[0]][x[1]]==player) count++;
        return count;
    }
}
