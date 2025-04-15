package me.pixelbetyarok.world;

import javafx.scene.image.Image;

import java.io.Serializable;
import java.net.URL;
import java.util.Objects;

public enum Terrain implements Serializable {
    PLAIN(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/plain.png"))),
    HILL(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/hill.png"))),
    MOUNTAIN(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/mountain.png")));

    private final transient Image textureImage;
    Terrain(URL textureURL) {
        textureImage = new Image(textureURL.toString());
    }

    public Image getTextureImage() {
        return textureImage;
    }
}
