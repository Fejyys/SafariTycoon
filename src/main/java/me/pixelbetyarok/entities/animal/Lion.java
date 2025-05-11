package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Lion extends Carnivore {

    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Lion(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // endregion

    public static Class<? extends Carnivore> fromString(String string) {
        if (string.equals("lion")) {
            return Lion.class;
        }
        return null;
    }
    // endregion

    // region Getters and Setters
    public int getMaxAge() {
        return 15;
    }

    private static Image IMAGE; // Made non-final
    static {
        try {
            IMAGE = new Image(Objects
                    .requireNonNull(Gepard.class.getResource("/assets/graphics/animal/carnivore/Lion.png")).toString());
        } catch (RuntimeException e) {
            if (e.getMessage() != null && (e.getMessage().contains("Internal graphics not initialized yet")
                    || e.getMessage().contains("Toolkit not initialized"))) {
                IMAGE = null;
            } else {
                throw e;
            }
        } catch (NoClassDefFoundError e) {
            // JavaFX classes not found, set image to null
            IMAGE = null;
        } catch (ExceptionInInitializerError e) {
            // Error during JavaFX static initialization, set image to null
            IMAGE = null;
        }
    }

    @Override
    protected Image getImage() {
        return IMAGE;
    }

    @Override
    protected int getSize() {
        return 48;
    }

    @Override
    protected int getSellPrice() {
        return 75;
    }
    // endregion

}
