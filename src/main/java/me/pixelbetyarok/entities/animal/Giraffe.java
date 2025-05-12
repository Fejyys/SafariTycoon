package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Giraffe extends Herbivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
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

    public static Image IMAGE; // Changed from private static final

    static { // Added static initializer block
        try {
            IMAGE = new Image(
                    Objects.requireNonNull(Giraffe.class.getResource("/assets/graphics/animal/herbivore/Giraffe.png"))
                            .toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {
            System.err.println("Error loading Giraffe image: " + e.getMessage());
            IMAGE = null; // Or a placeholder image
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
