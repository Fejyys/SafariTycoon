package me.pixelbetyarok.entities;

import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.interfaces.Serializable;

public class Jeep implements Serializable, Purchasable {
    // region fields
    private int passengers;
    private int maxPassengers;
    // endregion

    // region Constructor
    // TODO: Add constructor
    // endregion

    // region functions
    private void moveToEntrance() {
        // TODO: Implement moveToEntrance
    }

    private void moveToExit() {
        // TODO: Implement moveToExit
    }
    // endregion

    // region Serializable
    @Override
    public String serialize() {
        return "Jeep"; // TODO: Implement serialize
    }

    @Override
    public void deserialize(String data) {
        // TODO: Implement deserialize
    }
    // endregion
    
    // region Purchasable
    @Override
    public void buy() {
        // TODO: implement buy
    }

    @Override
    public void sell() {
        // TODO: implement sell
    }    
    // endregion

    // region Getters and Setters
    // TODO: Add getters and setters
    // endregion    
}
