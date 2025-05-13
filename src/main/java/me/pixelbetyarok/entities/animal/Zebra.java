package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

/**
 * Represents a zebra, a herbivorous animal in the simulation.
 * Zebras have specific behaviors and characteristics as herbivores.
 */
public class Zebra extends Herbivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor

    /**
     * Constructs a Zebra at the specified position.
     *
     * @param position the initial position of the zebra
     */
    public Zebra(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // endregion

    // region Getters and Setters
    public int getMaxAge()
    {
        return 30;
    }

    public static Image IMAGE;

    static {
        try {
            IMAGE = new Image(
                    Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/herbivore/Zebra.png"))
                            .toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {
            IMAGE = null;
        }
    }

    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 52;
    }

    @Override
    protected int getSellPrice()
    {
        return 50;
    }
    // endregion
    
}
