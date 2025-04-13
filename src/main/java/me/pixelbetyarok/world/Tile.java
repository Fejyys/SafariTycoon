package me.pixelbetyarok.world;

import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import me.pixelbetyarok.interfaces.Purchasable;

public class Tile implements Purchasable {
    // region fields
    public static final int SIZE = 64;
    private int resource;
    private final int posX;
    private final int posY;
    private final double height;
    private final double movementSpeed;
    private final double viewRange;
    private Nature nature;
    private final Terrain terrain;
    private boolean modifiable = true;
    // endregion
    private transient StackPane view = new StackPane();

    // region constructors
    public Tile(int posX, int posY, double height, Terrain terrain, Nature nature) {
        this.posX = posX;
        this.posY = posY; // TODO: Tile position
        this.height = height;
        this.terrain = terrain;
        this.nature = nature;
        view.getChildren().add(new ImageView(terrain.getTextureImage()));
        view.getChildren().add(new ImageView(nature.getTextureImage()));

        this.movementSpeed = switch (this.terrain) {
            case PLAIN -> 1.0;
            case HILL -> 0.75;
            case MOUNTAIN -> 0.25;
        };

        this.viewRange = switch (this.terrain) {
            case PLAIN -> 1.0;
            case HILL -> 1.25;
            case MOUNTAIN -> 1.75;
        };

        this.resource = switch (this.nature) {
            case EMPTY -> 0;
            case GRASS -> 10;
            case BUSH -> 5;
            case TREE -> 3;
            case ROAD -> 0;
            case WATER -> 0;
        };

        updateView();
        System.out.println("updateView CONSTRUCTOR");
    }
    // endregion

    // region functions
    // endregion

    // region Purchasable
    @Override
    public void buy() {
        // TODO: Implement buy
    }

    @Override
    public void sell() {
        // TODO: Implement sell
    }
    // endregion

    // region Getters and Setters

    public void changeView(String url){
        view.getChildren().removeAll();
        view.getChildren().add(new ImageView(terrain.getTextureImage()));
        view.getChildren().add(new ImageView(url));

        System.out.println("updateView URL ROAD" + url);
    }

    public double getMovementSpeed() {
        return movementSpeed;
    }

    public double getViewRange() {
        return viewRange;
    }

    public Nature getNature() {
        return nature;
    }
    public void setNature(Nature nature) {
        this.nature = nature;
    }

    public int getResource() {
        return resource;
    }

    public Terrain getTerrain(){ return terrain; }

    public StackPane getView() {
        return view;
    }

    public void updateView()
    {
        if(view == null) view = new StackPane();
        view.getChildren().removeAll();
        view.getChildren().add(new ImageView(terrain.getTextureImage()));
        view.getChildren().add(new ImageView(nature.getTextureImage()));

        System.out.println("updateView BAAAD");
    }

    public double getHeight() { return height; }

    public void setUnmodifiable() { this.modifiable = false; }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }
    // endregion
}
