package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;
import org.junit.jupiter.api.Test;

import javafx.application.Platform;
import me.pixelbetyarok.core.Difficulty;
import me.pixelbetyarok.core.Engine;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;

class LionTest {

    @BeforeAll
    static void beforeAll() {
        try {
            if (!Platform.isFxApplicationThread()) {
                Platform.startup(() -> {
                });
            }
        } catch (IllegalStateException e) {
            // Platform already started
        }
    }

    @BeforeEach
    void setUp() {
        Engine.createInstance("testGame", Difficulty.EASY, 123L);
    }

    @Test
    void lionInitialization() {
        Point position = new Point(0, 0);
        Lion lion = new Lion(position);
        assertEquals(position, lion.getPosition());
        assertEquals(48, lion.getSize());
        assertEquals(75, lion.getSellPrice());
        assertEquals(15, lion.getMaxAge());
    }

    @Test
    void fromString() {
        assertEquals(Lion.class, Lion.fromString("lion"));
        assertNull(Lion.fromString("other"));
    }
}
