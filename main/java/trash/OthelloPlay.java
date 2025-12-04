    package trash;

    import model.Board;
    import model.Move;
    import model.Player;

    import java.util.List;

    public class OthelloPlay {
        private Board board;
        private Player player1, player2;

        public OthelloPlay(Player p1, Player p2) {
            this.board = new Board();
            this.player1 = p1;
            this.player2 = p2;
        }

        public void play() {
            int currentPlayer = Board.BLACK;
            int count = 1;
            while (!board.getValidMoves(Board.BLACK).isEmpty() || !board.getValidMoves(Board.WHITE).isEmpty()) {
                List<Move> moves = board.getValidMoves(currentPlayer);
                if (!moves.isEmpty()) {
                    System.out.println("Danh sách nước đi hợp lệ: " + moves);
                    Move move = moves.get(0);
                    board.makeMove(move, currentPlayer);
                    System.out.println((currentPlayer == Board.BLACK ? "X" : "O") + " di chuyển ở tọa độ (" + move.x + "," + move.y + ")");
                    OthelloPrint.printCurrentBoard(board, currentPlayer);
                    System.out.println("-------BOARD-------");
                    System.out.println(currentPlayer == 0 ? "Tới lượt của X" : "Tới lượt của O");
                    OthelloPrint.printBoardWithValidMoves(board, -currentPlayer);
                    System.out.println("=========================" + "Lượt " + count++ + "==================================");
                }
                currentPlayer = -currentPlayer;
            }
            int[][] re = board.getBoard();
            int countForX = 0;
            int countForO = 0;
            for (int i = 0; i < re.length; i++)
                for (int j = 0; j < re[i].length; j++) {
                    if (re[i][j] == board.WHITE) countForO++;
                    if (re[i][j] == board.BLACK) countForX++;
                }
            System.out.println("Kết quả cuối cùng: X = " + countForX + ", O = " + countForO);
            if (countForX > countForO)
                System.out.println("X thắng!");
            else if (countForO > countForX) System.out.println("O thắng!");
            else System.out.println("Hòa!");
        }
    }
