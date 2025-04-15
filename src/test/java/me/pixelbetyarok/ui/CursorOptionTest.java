package me.pixelbetyarok.ui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CursorOptionTest {

    @Test
    void testValidMappings() {
        assertEquals(CursorOption.ROAD, CursorOption.toCursorOption("Road"));
        assertEquals(CursorOption.TREE, CursorOption.toCursorOption("Tree"));
        assertEquals(CursorOption.LION, CursorOption.toCursorOption("Lion"));
        assertEquals(CursorOption.GIRAFFE, CursorOption.toCursorOption("Giraffe"));
        assertEquals(CursorOption.RANGER, CursorOption.toCursorOption("Ranger"));
    }

    @Test
    void testInvalidMappingReturnsNone() {
        assertEquals(CursorOption.NONE, CursorOption.toCursorOption("Spaceship"));
        assertEquals(CursorOption.NONE, CursorOption.toCursorOption("Banana"));
        assertEquals(CursorOption.NONE, CursorOption.toCursorOption("")); // empty string
        assertEquals(CursorOption.NONE, CursorOption.toCursorOption(null)); // null case
    }

    @Test
    void testAllEnumValuesPresent() {
        CursorOption[] expected = {
                CursorOption.ROAD, CursorOption.GRASS, CursorOption.BUSH, CursorOption.TREE,
                CursorOption.WATER, CursorOption.REMOVE, CursorOption.GIRAFFE, CursorOption.ELEPHANT,
                CursorOption.ZEBRA, CursorOption.GEPARD, CursorOption.HYENA, CursorOption.LION,
                CursorOption.RANGER, CursorOption.NONE
        };
        assertArrayEquals(expected, CursorOption.values(), "Enum should contain all expected options");
    }
}
