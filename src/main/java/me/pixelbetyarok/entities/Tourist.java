package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Tourist extends EntityLogic {
    // region fields
    private int satisfaction;
    // endregion

    // region Constructor
    public Tourist() {
        super();
    }
    // endregion

    // region functions
    @Override
    public boolean onUpdate(double tpf) {
    return false;
    }
    // endregion

    // region Getters and Setters
    private static final Image IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/humans/Poacher.png")).toString());
    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 32;
    }
    // endregion
}
