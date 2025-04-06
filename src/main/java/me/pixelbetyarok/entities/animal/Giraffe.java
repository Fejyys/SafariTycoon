package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;

public class Giraffe extends Herbivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Giraffe(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // TODO: Add functions
    // endregion

    // region Serializable
    @Override
    public String serialize() {
        return "Giraffe"; // TODO: Implement serialize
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

    @Override
    public void update(double tpf) {

    }
    // endregion

    // region Getters and Setters
    // TODO: Add getters and setters
    // endregion
    
}
