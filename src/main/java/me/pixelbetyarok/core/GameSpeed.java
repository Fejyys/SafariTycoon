package me.pixelbetyarok.core;

public enum GameSpeed {
    PAUSE(0.0),
    HOUR(0.5),
    DAY(1.0),
    WEEK(2.0);

    private final double modifier;

    GameSpeed(double modifier) {
        this.modifier = modifier;
    }

    public double getModifier() {
        return modifier;
    }

    public double getTimeModifier() {
        return switch (this) {
            case PAUSE -> 0;
            case HOUR -> 0.25;
            case DAY -> 6;
            case WEEK -> 42;
        };
    }
    public static GameSpeed fromString(String speed)
    {
        return switch (speed) {
            case "PAUSE" -> PAUSE;
            case "HOUR" -> HOUR;
            case "DAY" -> DAY;
            case "WEEK" -> WEEK;
            default -> null;
        };
    }
}
