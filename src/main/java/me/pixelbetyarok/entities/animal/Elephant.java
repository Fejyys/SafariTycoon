package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

/**
 * Represents an elephant, a herbivorous animal in the simulation.
 * Elephants are a specific type of herbivore with unique characteristics.
 */
public class Elephant extends Herbivore {
    // region fields
    // endregion

    // region Constructor

    /**
     * Constructs an Elephant at the specified position.
     *
     * @param position the initial position of the elephant
     */
    public Elephant(Point position) {
        super(position);
    }

    // endregion
    public int getMaxAge() {
        return 25;
    }
    // region functions
    // endregion

    // region Getters and Setters

    public static Image IMAGE;

    static {
        try {
            IMAGE = new Image(
                    Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/herbivore/Elephant.png"))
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
        return 64;
    }

    @Override
    protected int getSellPrice() {
        return 75;
    }
    // endregion
}
