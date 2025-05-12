package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.core.Difficulty;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.world.Point;
import org.junit.jupiter.api.Test;

import javafx.application.Platform;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

class ZebraTest {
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
    void zebraInitialization() {
        Point position = new Point(0, 0);
        Zebra zebra = new Zebra(position);
        assertEquals(position, zebra.getPosition());
        assertEquals(52, zebra.getSize());
        assertEquals(50, zebra.getSellPrice());
        assertEquals(30, zebra.getMaxAge());
    }

}
