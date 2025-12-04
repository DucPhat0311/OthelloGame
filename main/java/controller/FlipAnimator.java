    package controller;

    import javafx.animation.ScaleTransition;
    import javafx.scene.paint.Color;
    import javafx.scene.shape.Circle;
    import javafx.util.Duration;
    import model.Board;
    import model.Move;

    import java.util.ArrayList;
    import java.util.List;

    public class FlipAnimator {

        /** Animation lật 1 quân cờ */
        public void flipPiece(Circle piece, int newColor) {
            ScaleTransition st1 = new ScaleTransition(Duration.millis(150), piece);
            st1.setFromX(1);
            st1.setToX(0);

            st1.setOnFinished(e -> {
                piece.setFill(newColor == Board.BLACK ? Color.BLACK : Color.WHITE);

                ScaleTransition st2 = new ScaleTransition(Duration.millis(150), piece);
                st2.setFromX(0);
                st2.setToX(1);
                st2.play();
            });

            st1.play();
        }

        /** Kiểm tra ô (i,j) có nằm trong danh sách quân bị lật không */
        public boolean isFlippedCell(int i, int j, List<Move> flipped) {
            for (Move m : flipped) {
                if (m.getRow() == i && m.getColumn() == j)
                    return true;
            }
            return false;
        }




    }
