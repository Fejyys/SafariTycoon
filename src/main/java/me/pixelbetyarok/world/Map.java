package me.pixelbetyarok.world;

import java.util.ArrayList;
import me.pixelbetyarok.interfaces.Serializable;

public class Map implements Serializable {

    public Map(ArrayList<ArrayList<Tile>> tiles) {
        this.tiles = tiles;
    }

    // region fields
    private ArrayList<ArrayList<Tile>> tiles;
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
    public ArrayList<ArrayList<Tile>> getTiles() {
        return tiles;
    }
    // endregion
}
