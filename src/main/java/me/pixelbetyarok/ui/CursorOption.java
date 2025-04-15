package me.pixelbetyarok.ui;

import java.io.Serializable;

public enum CursorOption implements Serializable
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
