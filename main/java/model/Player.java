package model;

public abstract class Player {
    protected int color;

    public Player(int color) {
        this.color = color;
    }

    public int getColor() {
        return color;
    }

    public abstract Move getMove(Board board);

}