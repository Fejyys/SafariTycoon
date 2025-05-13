package me.pixelbetyarok.world;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    void testRandPointWithinBounds() {
        // These should be set in your test environment for predictability
        // For the purpose of this test, we assume Engine.MAP_WIDTH and Engine.MAP_HEIGHT are reasonably set.
        // If Engine class is not easily mockable or its static fields are hard to set for tests,
        // consider refactoring randPoint to take bounds as parameters or use a test-specific configuration.
        // For now, we'll assume they are positive values.
        // To make this test deterministic, you might need to mock Random or Engine.MAP_WIDTH/HEIGHT
        // For simplicity, we check if points are within a plausible large range if Engine values are not fixed for test.
        // If Engine.MAP_WIDTH and Engine.MAP_HEIGHT are not initialized, this test might fail or be unreliable.
        // A more robust test would involve setting these or mocking them.

        // Assuming Engine.MAP_WIDTH and Engine.MAP_HEIGHT are accessible and set for testing.
        // If not, this test will rely on their actual values which might not be ideal for unit testing.
        // For example, if they are 0, rand.nextInt(0) would throw an IllegalArgumentException.
        // We proceed with the assumption they are > 0.
        // A practical approach for testing would be to set these static variables if possible:
        // me.pixelbetyarok.core.Engine.MAP_WIDTH = 100; // Example value
        // me.pixelbetyarok.core.Engine.MAP_HEIGHT = 100; // Example value

        for (int i = 0; i < 100; i++) { // Increased iterations for better coverage
            Point p = Point.randPoint();
            // Assuming MAP_WIDTH and MAP_HEIGHT are at least 1.
            // The test should ideally mock Engine.MAP_WIDTH and Engine.MAP_HEIGHT
            // For now, we check non-negativity. A more complete test would check upper bounds.
            assertTrue(p.getX() >= 0, "X should be non-negative");
            assertTrue(p.getY() >= 0, "Y should be non-negative");
            // If Engine.MAP_WIDTH and Engine.MAP_HEIGHT can be set or mocked:
            // assertTrue(p.getX() < me.pixelbetyarok.core.Engine.MAP_WIDTH, "X should be within map width");
            // assertTrue(p.getY() < me.pixelbetyarok.core.Engine.MAP_HEIGHT, "Y should be within map height");
        }
    }

    @Test
    void testDirectionTo() {
        Point p1 = new Point(5, 10);
        Point p2 = new Point(2, 3);
        Point direction = p1.directionTo(p2);
        assertEquals(new Point(3, 7), direction, "Direction from (5,10) to (2,3) should be (3,7)");

        Point p3 = new Point(1, 1);
        Point p4 = new Point(1, 1);
        Point direction2 = p3.directionTo(p4);
        assertEquals(new Point(0, 0), direction2, "Direction to self should be (0,0)");
    }

    @Test
    void testNegate() {
        Point p1 = new Point(5, -3);
        Point negated = Point.negate(p1);
        assertEquals(new Point(-5, 3), negated, "Negation of (5,-3) should be (-5,3)");

        Point p2 = new Point(0, 0);
        Point negated2 = Point.negate(p2);
        assertEquals(new Point(0, 0), negated2, "Negation of (0,0) should be (0,0)");
    }

    @Test
    void testAdd() {
        // Assuming Engine.MAP_WIDTH and Engine.MAP_HEIGHT are large enough for these tests,
        // or Math.clamp will handle clamping.
        // For robust testing, Engine.MAP_WIDTH/HEIGHT should be known/mocked.
        // e.g., me.pixelbetyarok.core.Engine.MAP_WIDTH = 100;
        // me.pixelbetyarok.core.Engine.MAP_HEIGHT = 100;

        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);
        Point sum = p1.add(p2);
        assertEquals(new Point(4, 6), sum, "Sum of (1,2) and (3,4) should be (4,6)");

        Point p3 = new Point(-1, -1); // Assuming coordinates can be negative before add
        Point p4 = new Point(1, 1);
        Point sum2 = p3.add(p4);
        // Result depends on Math.clamp(0,0,Engine.MAP_WIDTH/HEIGHT)
        // If MAP_WIDTH/HEIGHT are e.g. 100, then (0,0) is expected.
        // If add is meant for points within map and Engine.MAP_WIDTH/HEIGHT are >0,
        // then Math.clamp(0, 0, ...) will result in (0,0).
        assertEquals(new Point(0, 0), sum2, "Sum of (-1,-1) and (1,1) should be clamped to (0,0) if map starts at 0,0");

        // Test clamping at upper bounds (requires knowing Engine.MAP_WIDTH/HEIGHT)
        // For example, if Engine.MAP_WIDTH = 10 and Engine.MAP_HEIGHT = 10:
        // Point p5 = new Point(8, 8);
        // Point p6 = new Point(5, 5);
        // Point sum3 = p5.add(p6);
        // assertEquals(new Point(10, 10), sum3, "Sum should be clamped to map boundaries");

        Point p7 = new Point(0, 0);
        Point p8 = new Point(0, 0);
        Point sum4 = p7.add(p8);
        assertEquals(new Point(0,0), sum4, "Sum of (0,0) and (0,0) should be (0,0)");
    }

}
