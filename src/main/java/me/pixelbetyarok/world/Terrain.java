package me.pixelbetyarok.world;

import javafx.scene.image.Image;

import java.net.URL;
import java.util.Objects;

/**
 * Represents different terrain types in the game world.
 * Each terrain type has an associated texture image from resources
 * and affects movement speed and visibility.
 */
public enum Terrain {
    PLAIN(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/plain.png"))),
    HILL(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/hill.png"))),
    MOUNTAIN(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/mountain.png")));

    private transient Image textureImage = null;

    /**
     * Constructs a Terrain enum with the specified texture URL.
     * Handles various exceptions that might occur during image loading.
     *
     * @param textureURL The URL to the texture image resource
     */
    Terrain(URL textureURL) {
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
