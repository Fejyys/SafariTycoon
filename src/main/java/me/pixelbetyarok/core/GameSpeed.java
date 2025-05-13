package me.pixelbetyarok.core;

/**
 * Represents the different speed settings for game time progression.
 * Each speed has a modifier that affects how quickly time passes in the game.
 */
public enum GameSpeed {
    PAUSE(0.0),
    HOUR(1.0),
    DAY(3.0),
    WEEK(10.0);

    private final double modifier;

    /**
     * Constructs a GameSpeed enum with the specified time modifier.
     *
     * @param modifier The time progression multiplier
     */
    GameSpeed(double modifier) {
        this.modifier = modifier;
    }


    public double getModifier() {
        return modifier;
    }
}
