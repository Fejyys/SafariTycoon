package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Gepard extends Carnivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Gepard(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // TODO: Add functions
    // endregion

    public static Class<? extends Carnivore> fromString(String string) {
        if (string.equals("gepard")) {
            return Gepard.class;
        }
        return null;
    }

    // region Getters and Setters
    public int getMaxAge() {
        return 10;
    }

    public static Image IMAGE; // Changed from private static final to public static

    static { // Added static initializer block
        try {
            IMAGE = new Image(
                    Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/carnivore/Gepard.png"))
                            .toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {
            System.err.println("Error loading Gepard image: " + e.getMessage());
            IMAGE = null; // Or a placeholder image
        }
    }

    @Override
    protected Image getImage() {
        return IMAGE;
    }

    @Override
    protected int getSize() {
        return 44;
    }

    @Override
    protected int getSellPrice() {
        return 50;
    }
    // endregion

}
