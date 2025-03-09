package me.pixelbetyarok.entities;

import me.pixelbetyarok.interfaces.Purchasable;

public class Ranger extends Entity implements Purchasable {
    // region fields
    private int salary;
    // TODO: Add fields
    // endregion

    // region Constructor
    // TODO: Add constructor
    // endregion

    // region functions
    public void patrol() {
        // TODO: Implement patrol
    }

    private void leaveIfNoSalary() {
        // TODO: Implement leaveIfNoSalary
    }
    // endregion


    // region Serializable
    @Override
    public String serialize() {
        return "Ranger"; // TODO: Implement serialize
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
    // TODO: Add Getters and Setters
    // endregion
}
