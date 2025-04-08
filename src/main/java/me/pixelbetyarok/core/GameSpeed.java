package me.pixelbetyarok.core;

public enum GameSpeed {
    PAUSE,
    HOUR,
    DAY,
    WEEK;

    public double getModifier() {
        return switch (this) {
            case PAUSE -> 0.0;
            case HOUR -> 1.0;
            case DAY -> 2.0;
            case WEEK -> 4.0;
        };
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
