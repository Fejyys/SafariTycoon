package me.pixelbetyarok.ui;

public enum CursorOption
{
    ROAD,
    GRASS,
    BUSH,
    TREE,
    WATER,
    REMOVE,
    NONE;

    public static CursorOption toCursorOption(final String value)
    {
        return switch (value) {
            case "Road" -> ROAD;
            case "Grass" -> GRASS;
            case "Bush" -> BUSH;
            case "Tree" -> TREE;
            case "Water" -> WATER;
            case "Remove" -> REMOVE;
            default -> NONE;
        };
    }
}
