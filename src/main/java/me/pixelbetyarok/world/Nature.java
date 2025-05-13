package me.pixelbetyarok.world;

import javafx.scene.image.Image;

import java.net.URL;
import java.util.Objects;

/**
 * Represents the different types of natural features that can be placed on tiles.
 * Each nature type has an associated texture image from resources.
 */
public enum Nature {
    EMPTY(Objects.requireNonNull(Nature.class.getResource("/textures/nature/empty.png"))),
    GRASS(Objects.requireNonNull(Nature.class.getResource("/textures/nature/grass.png"))),
    BUSH(Objects.requireNonNull(Nature.class.getResource("/textures/nature/bush.png"))),
    TREE(Objects.requireNonNull(Nature.class.getResource("/textures/nature/tree.png"))),
    ROAD(Objects.requireNonNull(Nature.class.getResource("/textures/nature/horizontal.png"))),
    WATER(Objects.requireNonNull(Nature.class.getResource("/textures/nature/water.png")));

    private transient Image textureImage; // Made non-final

    /**
     * Constructs a Nature enum with the specified texture URL.
     * Handles various exceptions that might occur during image loading.
     *
     * @param textureURL The URL to the texture image resource
     */
    Nature(URL textureURL) {
        try {
            this.textureImage = new Image(textureURL.toString());
        } catch (RuntimeException e) {
            if (e.getMessage() != null && (e.getMessage().contains("Internal graphics not initialized yet")
                    || e.getMessage().contains("Toolkit not initialized"))) {
                // JavaFX not initialized, set image to null
                this.textureImage = null;
            } else {
                throw e; // Re-throw other RuntimeExceptions
            }
        } catch (NoClassDefFoundError e) {
            // JavaFX classes not found, set image to null
            this.textureImage = null;
        } catch (ExceptionInInitializerError e) {
            // Error during JavaFX static initialization, set image to null
            this.textureImage = null;
        }
    }

    public Image getTextureImage() {
        return textureImage;
    }
}
