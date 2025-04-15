package me.pixelbetyarok.world;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// testRandPointWithinBounds MISSING

public class PointTest {

    @Test
    void testConstructorAndGetters() {
        Point point = new Point(3, 7);
        assertEquals(3, point.getX());
        assertEquals(7, point.getY());
    }

    @Test
    void testSetters() {
        Point point = new Point(0, 0);
        point.setX(5);
        point.setY(10);
        assertEquals(5, point.getX());
        assertEquals(10, point.getY());
    }

    @Test
    void testEqualsAndHashCode() {
        Point p1 = new Point(4, 4);
        Point p2 = new Point(4, 4);
        Point p3 = new Point(3, 4);

        assertEquals(p1, p2);
        assertNotEquals(p1, p3);
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @Test
    void testToStringFormat() {
        Point point = new Point(1, 2);
        assertEquals("Point{x=1, y=2}", point.toString());
    }

    @Test
    void testDistanceTo() {
        Point a = new Point(1, 1);
        Point b = new Point(4, 5);
        assertEquals(7, a.distanceTo(b), "Manhattan distance should be 7");
    }

    @Test
    void testAngleTo() {
        Point a = new Point(0, 0);
        Point b = new Point(1, 1);
        double angle = a.angleTo(b);

        assertEquals(Math.PI / 4, angle, 0.0001, "Angle from (0,0) to (1,1) should be π/4");
    }

    /*
    @Test
    void testRandPointWithinBounds() {
        // These should be set in your test environment for predictability
        Engine.MAP_WIDTH = 100;
        Engine.MAP_HEIGHT = 100;

        for (int i = 0; i < 10; i++) {
            Point p = Point.randPoint();
            assertTrue(p.getX() >= 0 && p.getX() < 100, "X should be within map width");
            assertTrue(p.getY() >= 0 && p.getY() < 100, "Y should be within map height");
        }
    }

     */
}
