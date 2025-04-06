package me.pixelbetyarok.ui;

public enum CursorOption
{
    Road,
    Grass,
    Bush,
    Tree,
    Water,
    Remove,
    None;

    public static CursorOption toCursorOption(final String value)
    {
        return switch (value) {
            case "Road" -> Road;
            case "Grass" -> Grass;
            case "Bush" -> Bush;
            case "Tree" -> Tree;
            case "Water" -> Water;
            case "Remove" -> Remove;
            default -> None;
        };
    }
}
