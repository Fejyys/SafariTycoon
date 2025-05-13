package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

/**
 * Represents a giraffe, a herbivorous animal in the simulation.
 * Giraffes have specific behaviors and characteristics as herbivores, including a faster base speed.
 */
public class Giraffe extends Herbivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    /**
     * Constructs a Giraffe at the specified position.
     * Initializes with a faster base speed than other herbivores.
     *
     * @param position the initial position of the giraffe
     */
    public Giraffe(Point position) {
        super(position);
        baseSpeed = 2.5;
    }
    // endregion

    // region functions
    // TODO: Add functions
    // endregion


    // region Getters and Setters
    public int getMaxAge()
    {
        return 25;
    }

    public static Image IMAGE;

    static {
        try {
            IMAGE = new Image(
                    Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/herbivore/Giraffe.png"))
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
        return 60;
    }
    // endregion
    
}
