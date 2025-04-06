package me.pixelbetyarok.entities;

import me.pixelbetyarok.entities.animal.Animal;
import me.pixelbetyarok.world.Point;

public class Poacher extends EntityLogic {
    // region fields
    private boolean visible;

    // TODO: Add fields
    // endregion

    // region Constructor
    public Poacher(Point position) {
        super(position);
    }
    // endregion

    // region functions
    private void hunt(Animal animal) {
        // TODO: Implement hunt
    }
    // endregion


    // region Serializable
    @Override
    public String serialize() {
        return "Poacher"; // TODO: Implement serialize
    }

    @Override
    public void deserialize(String data) {
        // TODO: Implement deserialize
    }

    @Override
    public void update(double tpf) {

    }
    // endregion
    
    // region Getters and Setters
    // endregion
}
