    package model;

    import javafx.scene.image.Image;
    import javafx.scene.layout.*;

    import java.util.ArrayList;
    import java.util.List;

    public class Board {
        public static final int EMPTY = 0;
        public static final int BLACK = 1;
        public static final int WHITE = -1;
        private int[][] board;

        public Board() {
            board = new int[8][8];
            initialize();
        }

        public void initialize() {
            for (int i = 0; i < 8; i++)
                for (int j = 0; j < 8; j++) {
                    board[i][j] = EMPTY;
                }
            board[3][3] = WHITE;
            board[3][4] = BLACK;
            board[4][3] = BLACK;
            board[4][4] = WHITE;
        }

        public int[][] getBoard() {
            return board;
        }

        public boolean isValidMove(int x, int y, int player) {
            if (board[x][y] != EMPTY) return false;
            int opponent = -player;
            int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
            int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
            for (int dir = 0; dir < 8; dir++) {
                int i = x + dx[dir];
                int j = y + dy[dir];
                boolean foundOpponent = false; // đi theo hướng được chọn sau khi thấy opponent
                while (i >= 0 && i < 8 && j >= 0 && j < 8 && board[i][j] == opponent) {
                    foundOpponent = true;
                    i += dx[dir];
                    j += dy[dir];
                } // kiểm tra điều kiện hợp lệ ko // kẹp đc ít nhất 1 quân của đối thủ và kết thúc bằng quân của mình
                if (foundOpponent && i >= 0 && i < 8 && j >= 0 && j < 8 && board[i][j] == player) return true;
            } // không có hướng nào hợp lệ cả
            return false;
        }

        public void makeMove(Move move, int player) {
            List<Move> flipped = new ArrayList<>();
            int x = move.x;
            int y = move.y;

            // kiểm tra xong, hợp lí mới lật
            if (!isValidMove(x, y, player))
                return; // thấy hợp lí rồi thì đặt quân mình xuống bàn cờ trước và sau đó sẽ lật các quân bị kẹp
            board[x][y] = player;
            // quân đứa khác
            int opponent = -player;
            int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
            int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
            for (int dir = 0;
                    dir < 8; dir++) {
                int i = x + dx[dir];
                int j = y + dy[dir];
                if (i >= 0 && i < 8 && j >= 0 && j < 8 && board[i][j] == opponent) {
                    int endX = i, endY = j;
                    // lưu lại vị trí gặp thg đối thủ đầu tiên để còn có cái mà quay về LẬT // đi từ vị trí gặp thg đối thủ đầu tiên cho tới khi vị trí của player // suy ra opponent đã bị kẹp giữa 2 quân player
                    while (endX >= 0 && endX < 8 && endY >= 0 && endY < 8 && board[endX][endY] == opponent) {
                        endX += dx[dir];
                        endY += dy[dir];
                    }
                    if (endX >= 0 && endX < 8 && endY >= 0 && endY < 8 && board[endX][endY] == player) {
                        int flipX = i, flipY = j;
                        while (flipX != endX || flipY != endY) {
                            board[flipX][flipY] = player;
                            flipX += dx[dir];
                            flipY += dy[dir];
                        }
                    }
                }
            }
        }

        // danh sách nước đi hợp lí
        public List<Move> getValidMoves(int player) {
            List<Move> validMoves = new ArrayList<>();
            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 8; j++) {
                    if (board[i][j] == EMPTY && isValidMove(i, j, player)) {
                        validMoves.add(new Move(i, j));
                    }
                }
            }
            return validMoves;
        }

        // tao ban sao board de tim bestMove
        public Board clone() {
            Board copy = new Board();
            int[][] newBoard = new int[8][8];

            for (int i = 0; i < 8; i++)
                for (int j = 0; j < 8; j++)
                    newBoard[i][j] = this.board[i][j];

            copy.board = newBoard;
            return copy;
        }

        // danh sach nc quan co bi lat
        public List<Move> makeMoveWithFlipped(Move move, int player) {
            List<Move> flipped = new ArrayList<>();

            // thực hiện move
            int[][] directions = { {-1,-1}, {-1,0}, {-1,1}, {0,-1}, {0,1}, {1,-1}, {1,0}, {1,1} };
            for (int[] dir : directions) {
                List<Move> toFlip = checkDirection(move.getRow(), move.getColumn(), dir[0], dir[1], player);
                for (Move m : toFlip) {
                    board[m.getRow()][m.getColumn()] = player;
                }
                flipped.addAll(toFlip);
            }

            // đặt quân mới
            board[move.getRow()][move.getColumn()] = player;

            return flipped;
        }

        // kiem tra huong de lat
        private List<Move> checkDirection(int x, int y, int dx, int dy, int player) {
            List<Move> toFlip = new ArrayList<>();
            int opponent = -player;
            int i = x + dx;
            int j = y + dy;

            while (i >= 0 && i < 8 && j >= 0 && j < 8 && board[i][j] == opponent) {
                toFlip.add(new Move(i, j));
                i += dx;
                j += dy;
            }

            if (i < 0 || i >= 8 || j < 0 || j >= 8 || board[i][j] != player) {
                toFlip.clear();
            }
            return toFlip;
        }


    }