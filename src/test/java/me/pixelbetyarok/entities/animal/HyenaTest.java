package me.pixelbetyarok.entities.animal;

import javafx.application.Platform;
import me.pixelbetyarok.core.Difficulty;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.world.Point;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class HyenaTest {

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
    void hyenaInitialization() {
        Point position = new Point(0, 0);
        Hyena hyena = new Hyena(position);
        hyena.createView(); // Call createView to initialize the image
        assertEquals(position, hyena.getPosition());
        assertNotNull(hyena.getImage()); // Depending on headless environment, this might need adjustment
        assertEquals(40, hyena.getSize());
        assertEquals(60, hyena.getSellPrice());
        assertEquals(12, hyena.getMaxAge());
    }

    @Test
    void fromString() {
        assertEquals(Hyena.class, Hyena.fromString("hyena"));
        assertNull(Hyena.fromString("other"));
    }
}
