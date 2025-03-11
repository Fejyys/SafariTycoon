package me.pixelbetyarok.world;

import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.interfaces.Serializable;

public class Tile implements Serializable, Purchasable {
    // region fields
    private int resource;
    private final int posX;
    private final int posY;
    private double movementSpeed;
    private double viewRange;
    private Nature terrain;
    private Terrain nature;
    // endregion

    // region constructors
    public Tile(int posX, int posY) {
        this.posX = posX;
        this.posY = posY;
        // TODO: Implement constructor
    }
    // endregion

    // region functions
    // TODO: Functions?
    // endregion

    // region Serializable
    @Override
    public String serialize() {
        return "Tile"; // TODO: Implement serialization
    }

    @Override
    public void deserialize(String data) {
        // TODO: Implement deserialization
    }
    // endregion

    // region Purchasable
    @Override
    public void buy() {
        // TODO: Implement buy
    }

    @Override
    public void sell() {
        // TODO: Implement sell
    }
    // endregion

    // region Getters and Setters
    public double getMovementSpeed() {
        return movementSpeed;
    }

    public double getViewRange() {
        return viewRange;
    }

    public int getResource() {
        return resource;
    }

    // TODO: Add Getters and Setters?
    // endregion
}
