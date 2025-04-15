package me.pixelbetyarok.world;

import java.io.Serializable;
import java.util.ArrayList;

public class Map implements Serializable {

    // region fields
    private ArrayList<ArrayList<Tile>> tiles;
    private Tile entrance, exit;
    // endregion

    // region constructor
    public Map(ArrayList<ArrayList<Tile>> tiles) {
        this.tiles = tiles;
    }
    // endregion


    // region functions
    // TODO: Add functions?
    // endregion

    // region Getters and Setters
    public ArrayList<ArrayList<Tile>> getTiles() {
        return tiles;
    }

    public Tile getTile(Point point)
    {
        return tiles.get(point.getY()).get(point.getX());
    }
    public Tile getEntrance() {
        return entrance;
    }

    public void setEntrance(Tile entrance) {
        this.entrance = entrance;
    }

    public Tile getExit() {
        return exit;
    }

    public void setExit(Tile exit) {
        this.exit = exit;
    }
    // endregion
}
