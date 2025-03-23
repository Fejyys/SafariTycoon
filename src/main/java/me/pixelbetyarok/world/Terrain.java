package me.pixelbetyarok.world;

import javafx.scene.image.Image;

import java.net.URL;
import java.util.Objects;

public enum Terrain {
    PLAIN(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/plain.png"))),
    HILL(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/hill.png"))),
    MOUNTAIN(Objects.requireNonNull(Terrain.class.getResource("/textures/terrain/mountain.png")));

    private final Image textureImage;
    Terrain(URL textureURL) {
        textureImage = new Image(textureURL.toString());
    }

    public Image getTextureImage() {
        return textureImage;
    }
}
