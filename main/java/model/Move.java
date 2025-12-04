package model;

public class Move {
    public int x, y;

    public Move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }

    public int getRow() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getColumn() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}