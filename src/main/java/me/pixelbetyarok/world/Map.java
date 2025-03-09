package me.pixelbetyarok.world;

import java.util.List;
import me.pixelbetyarok.interfaces.Serializable;

public class Map implements Serializable {

    // region fields
    private List<List<Tile>> tiles;
    // endregion

    // region functions
    // TODO: Add functions?
    // endregion

    // region Serializable
    @Override
    public String serialize() {
        return "Map"; //TODO: Implement serialization
    }  

    @Override
    public void deserialize(String data) {
        // TODO: Implement deserialization
    }
    // endregion

    // region Getters and Setters
    public List<List<Tile>> getTiles() {
        return tiles;
    }
    // endregion
}
