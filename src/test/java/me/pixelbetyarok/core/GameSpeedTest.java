package me.pixelbetyarok.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameSpeedTest {

    @Test
    public void testPauseModifiers() {
        assertEquals(0.0, GameSpeed.PAUSE.getModifier(), "PAUSE modifier should be 0.0");
        assertEquals(0.0, GameSpeed.PAUSE.getTimeModifier(), "PAUSE timeModifier should be 0.0");
    }

    @Test
    public void testHourModifiers() {
        assertEquals(0.5, GameSpeed.HOUR.getModifier(), "HOUR modifier should be 0.5");
        assertEquals(0.25, GameSpeed.HOUR.getTimeModifier(), "HOUR timeModifier should be 0.25");
    }

    @Test
    public void testDayModifiers() {
        assertEquals(1.0, GameSpeed.DAY.getModifier(), "DAY modifier should be 1.0");
        assertEquals(6.0, GameSpeed.DAY.getTimeModifier(), "DAY timeModifier should be 6.0");
    }

    @Test
    public void testWeekModifiers() {
        assertEquals(2.0, GameSpeed.WEEK.getModifier(), "WEEK modifier should be 2.0");
        assertEquals(42.0, GameSpeed.WEEK.getTimeModifier(), "WEEK timeModifier should be 42.0");
    }

    @Test
    public void testAllValuesPresent() {
        GameSpeed[] values = GameSpeed.values();
        assertArrayEquals(
                new GameSpeed[]{GameSpeed.PAUSE, GameSpeed.HOUR, GameSpeed.DAY, GameSpeed.WEEK},
                values,
                "GameSpeed enum should contain PAUSE, HOUR, DAY, and WEEK"
        );
    }
}