package controller;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.util.Duration;
import model.*;

import java.util.ArrayList;
import java.util.List;

import static model.Board.BLACK;
import static model.Board.WHITE;

public class OthelloController {

    @FXML private GridPane gridPane;
    @FXML private Label blackCountLabel;
    @FXML private Label whiteCountLabel;
    @FXML private Label statusLabel;
    @FXML private Button resetButton;

    private Board board;
    private Player blackPlayer;
    private Player whitePlayer;
    private int currentPlayer;

    // bien luu quan dat cuoi cung tren ban co
    private Move lastMove = null;

    // danh sach cac quan phai lat
    private List<Move> flipped = new ArrayList<>();

    // xu ly animation lat
    private final FlipAnimator animator = new FlipAnimator();

    @FXML
    public void initialize() {
        board = new Board();
        blackPlayer = new HumanPlayer(BLACK);
        whitePlayer = new AIPlayer(WHITE, 5);
        currentPlayer = BLACK;

        drawBoard();

        resetButton.setOnAction(e -> {
            board.initialize();
            lastMove = null;
            flipped.clear();
            currentPlayer = BLACK;
            drawBoard();
            updateCountsAndStatus();
        });
    }

    // ve len man hinh
    private void drawBoard() {
        gridPane.getChildren().clear();
        int[][] b = board.getBoard();

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                StackPane cell = new StackPane();
                cell.setPrefSize(60, 60);

                String style = "-fx-border-color:#2a2a2a;-fx-border-width:1;" +
                        "-fx-background-color:linear-gradient(to bottom,#145214,#0e3f0e);";
                if (currentPlayer == BLACK && board.isValidMove(i,j,BLACK)) style += ";-fx-background-color:yellow;";
                if (lastMove!=null && i==lastMove.getRow() && j==lastMove.getColumn())
                    style += ";-fx-border-color:red;-fx-border-width:3;";

                cell.setStyle(style);

                int value = b[i][j];
                if (value != Board.EMPTY) {
                    Circle piece = new Circle(22);
                    // xu ly animation lat
                    if (animator.isFlippedCell(i,j,flipped)) {
                        piece.setFill(value == BLACK ? Color.WHITE : Color.BLACK);
                        animator.flipPiece(piece,value);
                    } else {
                        piece.setFill(value==BLACK?Color.BLACK:Color.WHITE);
                    }
                    cell.getChildren().add(piece);
                }

                int x=i, y=j;
                cell.setOnMouseClicked(e -> handleCellClick(x,y));
                gridPane.add(cell,j,i);
            }
        }

        updateCountsAndStatus();
    }

    // xu ly nc di cua human
    private void handleCellClick(int row, int col) {
       // khong phai nguoi choi thi out
        if (currentPlayer != BLACK) return;
        // ko co nc di hop le out
        if (!board.isValidMove(row,col,BLACK)) return;

        // danh sach phai lat cua human
        flipped = board.makeMoveWithFlipped(new Move(row,col), BLACK);

        // nuoc di cuoi cung cua human duoc luu lai
        lastMove =  new Move(row, col);

        // chuyen luot
        currentPlayer = WHITE;

        // ve lai giao dien
        drawBoard();

        // game ket thuc roi choi gi nua
        if (gameEnd()) { showGameResult(); return; }

        // AI choi tu tu cham rai
        PauseTransition pause = new PauseTransition(Duration.seconds(0.5));

        // nguoi choi xong phai toi AI
        pause.setOnFinished(e -> handleAIMove());
        pause.play();
    }

    // xu ly nc di cua AI
    private void handleAIMove() {
        // lay nuoc di tot nhat cho AI
        Move bestMove = whitePlayer.getMove(board);
        if (bestMove != null) {
            // lay danh sach cac quan bi lat
            flipped = board.makeMoveWithFlipped(bestMove, WHITE);
            // nuoc di cuoi cung cua AI duoc luu lai
            lastMove = bestMove;
        }

        // chuyen luot
        currentPlayer = BLACK;

        // ve lai giao dien
        drawBoard();

        if (gameEnd()) showGameResult();
    }


    // khi ko BLack AND White ko co nuoc di hop le ==> END GAME
    private boolean gameEnd() {
        return board.getValidMoves(BLACK).isEmpty() && board.getValidMoves(WHITE).isEmpty();
    }

    // hien thi luot choi
    private void updateCountsAndStatus() {
        int black=0, white=0;
        for (int[] re : board.getBoard()) for (int i : re) {
            if (i==BLACK) black++; else if (i==WHITE) white++;
        }
        blackCountLabel.setText(""+black);
        whiteCountLabel.setText(""+white);
        if (gameEnd()) statusLabel.setText("Kết thúc");
        else if (currentPlayer==BLACK) statusLabel.setText("Lượt: Đen");
        else statusLabel.setText("Lượt: Trắng");
    }

    // hien thi ket qua cuoc choi
    private void showGameResult() {
        int black=0, white=0;
        for (int[] re : board.getBoard()) for (int i : re) {
            if (i==BLACK) black++; else if (i==WHITE) white++;
        }

        String message;
        if (black > white) message = "Đen thắng!";
        else if (white > black) message = "Trắng thắng!";
        else message = "Hòa!";

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();

    }

}
