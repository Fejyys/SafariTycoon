package me.pixelbetyarok.entities.animal;

import java.util.List;
import java.util.Stack;

import me.pixelbetyarok.interfaces.Serializable;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

public class Group implements Serializable {
    // region fields
    private Point center;
    private List<Animal> animals;
    private Stack<Tile> foodMemory;
    private Stack<Tile> waterMemory;
    // endregion

    // region Constructor
    // TODO: Add constructor
    // endregion

    // region functions
    private void moveInGroup() {
        // TODO: Implement moveInGroup
    }
    // endregion

    // region Serializable
    public String serialize() {
            return "Group"; // TODO: Implement serialize
    }

    public void deserialize(String data) {
        // TODO: Implement deserialize
    }
    // endregion

    // region Getters and Setters
    // TODO: Add getters and setters
    // endregion
}
