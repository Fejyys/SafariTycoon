package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Zebra extends Herbivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Zebra(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // TODO: Add functions
    // endregion

    // region Getters and Setters
    public int getMaxAge()
    {
        return 30;
    }

    public static Image IMAGE; // Changed from private static final

    static { // Added static initializer block
        try {
            IMAGE = new Image(
                    Objects.requireNonNull(Zebra.class.getResource("/assets/graphics/animal/herbivore/Zebra.png"))
                            .toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {
            System.err.println("Error loading Zebra image: " + e.getMessage());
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
        return 50;
    }
    // endregion
    
}
