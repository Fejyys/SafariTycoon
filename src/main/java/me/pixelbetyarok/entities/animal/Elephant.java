package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Elephant extends Herbivore {
    // region fields
    // endregion

    // region Constructor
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
                    Objects.requireNonNull(Elephant.class.getResource("/assets/graphics/animal/herbivore/Elephant.png"))
                            .toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {
            System.err.println("Error loading Elephant image: " + e.getMessage());
            IMAGE = null; // Or a placeholder image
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
