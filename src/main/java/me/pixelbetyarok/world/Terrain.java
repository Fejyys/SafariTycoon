package me.pixelbetyarok.world;

import javafx.scene.image.Image;

import java.io.Serializable;
import java.net.URL;
import java.util.Objects;

public enum Terrain implements Serializable {
    PLAIN(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/plain.png"))),
    HILL(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/hill.png"))),
    MOUNTAIN(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/mountain.png")));

    private transient Image textureImage; // Made non-final

    Terrain(URL textureURL) {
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
