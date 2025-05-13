package me.pixelbetyarok.ui;

/**
 * Represents the different cursor modes available in the game interface.
 * Each option determines what action will occur when the player clicks on the game map.
 */
public enum CursorOption
{
    ROAD,
    GRASS,
    BUSH,
    TREE,
    WATER,
    REMOVE,
    GIRAFFE,
    ELEPHANT,
    ZEBRA,
    GEPARD,
    HYENA,
    LION,
    RANGER,
    NONE;

    /**
     * Converts a string value to the corresponding CursorOption enum.
     *
     * @param value The string representation of the cursor option
     * @return The matching CursorOption enum value, or NONE if no match is found
     */
    public static CursorOption toCursorOption(final String value)
    {
        return switch (value) {
            case "Road" -> ROAD;
            case "Grass" -> GRASS;
            case "Bush" -> BUSH;
            case "Tree" -> TREE;
            case "Water" -> WATER;
            case "Remove" -> REMOVE;
            case "Giraffe" -> GIRAFFE;
            case "Elephant" -> ELEPHANT;
            case "Zebra" -> ZEBRA;
            case "Gepard" -> GEPARD;
            case "Hyena" -> HYENA;
            case "Lion" -> LION;
            case "Ranger" -> RANGER;
            case null -> NONE;
            default -> NONE;
        };
    }

}
