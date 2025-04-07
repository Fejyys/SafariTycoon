package me.pixelbetyarok.world;

import java.util.ArrayList;

public class Map {

    public Map(ArrayList<ArrayList<Tile>> tiles) {
        this.tiles = tiles;
    }

    // region fields
    private ArrayList<ArrayList<Tile>> tiles;
    // endregion

    // region functions
    // TODO: Add functions?
    // endregion

    // region Getters and Setters
    public ArrayList<ArrayList<Tile>> getTiles() {
        return tiles;
    }
    // endregion
}
