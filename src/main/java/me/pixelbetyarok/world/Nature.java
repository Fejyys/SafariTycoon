package me.pixelbetyarok.world;

import javafx.scene.image.Image;

import java.io.Serializable;
import java.net.URL;
import java.util.Objects;

public enum Nature implements Serializable {
    EMPTY(Objects.requireNonNull(Nature.class.getResource("/textures/nature/empty.png"))),
    GRASS(Objects.requireNonNull(Nature.class.getResource("/textures/nature/grass.png"))),
    BUSH(Objects.requireNonNull(Nature.class.getResource("/textures/nature/bush.png"))),
    TREE(Objects.requireNonNull(Nature.class.getResource("/textures/nature/tree.png"))),
    ROAD(Objects.requireNonNull(Nature.class.getResource("/textures/nature/horizontal.png"))),
    WATER(Objects.requireNonNull(Nature.class.getResource("/textures/nature/water.png")));

    private final transient Image textureImage;
    Nature(URL textureURL) {
        textureImage = new Image(textureURL.toString());
    }

    public Image getTextureImage() {
        return textureImage;
    }
}
