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
        return null;
    }


}
