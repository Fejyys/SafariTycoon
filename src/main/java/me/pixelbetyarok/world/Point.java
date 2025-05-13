package me.pixelbetyarok.world;

import me.pixelbetyarok.core.Engine;

import java.io.Serializable;
import java.util.Objects;
import java.util.Random;

/**
 * Represents a 2D point with integer coordinates.
 * Used for positioning entities and map elements in the game world.
 */
public class Point implements Serializable {
    // region fields
    private int x;
    private int y;
    // endregion

    // region constructors
    /**
     * Constructs a Point with the specified x and y coordinates.
     *
     * @param x The x coordinate
     * @param y The y coordinate
     */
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

    /**
     * Calculates the angle from this point to another point.
     *
     * @param other The target point
     * @return The angle in radians
     */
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

    /**
     * Calculates the Manhattan distance between this point and another point.
     *
     * @param other The other point
     * @return The Manhattan distance (|x1-x2| + |y1-y2|)
     */
    public int distanceTo(Point other) {
        return Math.abs(this.x - other.x) + Math.abs(this.y - other.y);
    }

    /**
     * Calculates the direction vector from this point to another point.
     *
     * @param other The target point
     * @return A new Point representing the direction vector
     */
    public Point directionTo(Point other)
    {
        return new Point(this.x - other.x, this.y - other.y);
    }

    /**
     * Creates a new point with negated coordinates.
     *
     * @param other The point to negate
     * @return A new Point with negated x and y coordinates
     */
    public static Point negate(Point other)
    {
        return new Point(-other.x, -other.y);
    }

    /**
     * Adds another point to this point, clamping the result to the map boundaries.
     *
     * @param other The point to add
     * @return A new Point with coordinates clamped to the map boundaries
     */
    public Point add(Point other)
    {
        return new Point(Math.clamp(this.x + other.x,0,Engine.MAP_WIDTH), Math.clamp(this.y + other.y,0,Engine.MAP_HEIGHT));
    }

    /**
     * Generates a random point within the map boundaries.
     *
     * @return A new random Point
     */
    public static Point randPoint()
    {
        Random rand = new Random();
        return new Point(rand.nextInt(Engine.MAP_WIDTH), rand.nextInt(Engine.MAP_HEIGHT));
    }
}
