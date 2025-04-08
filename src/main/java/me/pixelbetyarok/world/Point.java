package me.pixelbetyarok.world;

public class Point {
    // region fields
    private int x;
    private int y;
    // endregion

    // region constructors
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    // endregion

    // region Getters and Setters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
    // endregion


    @Override
    public String toString() {
        return "Point{" +  "x=" + x + ", y=" + y + "}";
    }
}
