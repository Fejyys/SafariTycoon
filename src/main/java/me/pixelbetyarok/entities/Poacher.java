package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import me.pixelbetyarok.entities.animal.Animal;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Poacher extends EntityLogic {
    // region fields
    private boolean visible;
    // TODO: Add fields
    // endregion

    // region Constructor
    public Poacher(Point position) {
        super(position);
        baseSpeed = 0.5;
    }

    // endregion

    // region functions
    private void hunt(Animal animal) {
        // TODO: Implement hunt
    }

    @Override
    public boolean onUpdate(double tpf) {
    if(super.onUpdate(tpf))
    {
        setTarget(Point.randPoint());
    }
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
