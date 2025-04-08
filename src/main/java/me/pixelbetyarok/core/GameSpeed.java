package me.pixelbetyarok.core;

public enum GameSpeed {
    PAUSE(0.0),
    HOUR(1.0),
    DAY(2.0),
    WEEK(4.0);

    private final double modifier;

    GameSpeed(double modifier) {
        this.modifier = modifier;
    }

    public double getModifier() {
        return modifier;
    }
}
