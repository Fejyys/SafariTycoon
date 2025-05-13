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

    private transient Image textureImage = null;

    /**
     * Constructs a Nature enum with the specified texture URL.
     * Handles various exceptions that might occur during image loading.
     *
     * @param textureURL The URL to the texture image resource
     */
    Nature(URL textureURL) {
        try {
            textureImage = new Image(
                    Objects.requireNonNull(textureImage)
                            .toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {}
    }

    public Image getTextureImage() {
        return textureImage;
    }
}
