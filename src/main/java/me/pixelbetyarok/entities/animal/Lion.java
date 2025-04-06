package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;

public class Lion extends Carnivore {

    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Lion(Point position) {
        super(position);
    }
    // endregion

    // region functions
    @Override
    public void update(double tpf) {

    }
    // endregion

    // region Serializable
    @Override
    public String serialize() {
        return "Lion"; // TODO: Implement serialize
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
