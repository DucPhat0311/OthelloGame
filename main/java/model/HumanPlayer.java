package model;

public class HumanPlayer extends Player {
    public HumanPlayer(int color) {
        super(color);
    }

    @Override
    public Move getMove(Board board) {
        return null;
    }
}