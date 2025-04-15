package me.pixelbetyarok.world;

import me.pixelbetyarok.core.Engine;

import java.io.Serializable;
import java.util.Objects;
import java.util.Random;

public class Point implements Serializable {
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

    public double angleTo(Point other) {
        return Math.atan2(other.y - this.y, other.x - this.x);
    }
    // endregion


    @Override
    public String toString() {
        return "Point{" +  "x=" + x + ", y=" + y + "}";
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point point)) return false;
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public int distanceTo(Point other) {
        return Math.abs(this.x - other.x) + Math.abs(this.y - other.y);
    }

    public static Point randPoint()
    {
        Random rand = new Random();
        return new Point(rand.nextInt(Engine.MAP_WIDTH), rand.nextInt(Engine.MAP_HEIGHT));
    }
}
