package me.pixelbetyarok.world;

import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.interfaces.Purchasable;

import java.util.ArrayList;

public class Tile {
    // region fields
    public static final int SIZE = 64;
    private double resource;
    private final int posX;
    private final int posY;
    private final double height;
    private double movementSpeed;
    private final int viewRange;
    private Nature nature;
    private final Terrain terrain;
    private boolean modifiable = true;
    private ArrayList<EntityLogic> entities;
    // endregion
    private transient StackPane view = new StackPane();

    // region constructors
    public Tile(int posX, int posY, double height, Terrain terrain, Nature nature) {
        this.posX = posX;
        this.posY = posY; // TODO: Tile position
        this.height = height;
        this.terrain = terrain;
        this.nature = nature;
        this.entities = new ArrayList<>();
        view.getChildren().add(new ImageView(terrain.getTextureImage()));
        view.getChildren().add(new ImageView(nature.getTextureImage()));

        setMovementSpeed();

        this.viewRange = switch (this.terrain) {
            case PLAIN -> 1;
            case HILL -> 2;
            case MOUNTAIN -> 3;
        };

        resetResource();

        updateView();
    }
    // endregion

    // region functions
    // endregion
    public void resetResource()
    {
        this.resource = switch (this.nature) {
            case EMPTY -> 0;
            case GRASS -> 100;
            case BUSH -> 500;
            case TREE -> 1000;
            case ROAD -> 0;
            case WATER -> 0;
        };

        updateView();
    }
    // endregion

    // region functions
    // endregion


    // endregion

    // region Getters and Setters
    public void addEntity(EntityLogic entity) {
        this.entities.add(entity);
    }
    public void removeEntity(EntityLogic entity) {
        this.entities.remove(entity);
    }

    public ArrayList<EntityLogic> getEntities() {
        return entities;
    }


    public void changeView(String url){
        view.getChildren().removeAll();
        view.getChildren().add(new ImageView(terrain.getTextureImage()));
        view.getChildren().add(new ImageView(url));
    }

    public double getMovementSpeed() {
        return movementSpeed;
    }

    public int getViewRange() {
        return viewRange;
    }

    public Nature getNature() {
        return nature;
    }
    public void setNature(Nature nature) {
        this.nature = nature;
    }

    public double getResource() {
        return resource;
    }

    public Terrain getTerrain(){ return terrain; }

    public StackPane getView() {
        return view;
    }

    public void updateView()
    {
        setMovementSpeed();
        if(view == null) view = new StackPane();
        view.getChildren().removeAll();
        view.getChildren().add(new ImageView(terrain.getTextureImage()));
        view.getChildren().add(new ImageView(nature.getTextureImage()));
    }

    public void setMovementSpeed()
    {
        if(this.nature == Nature.WATER) this.movementSpeed = 0.125;
        else
        {
            this.movementSpeed = switch (this.terrain) {
                case PLAIN -> 1.0;
                case HILL -> 0.75;
                case MOUNTAIN -> 0.25;
            };
        }

    }
    public double getHeight() { return height; }

    public void setUnmodifiable() { this.modifiable = false; }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public void drainResource(double consumeAmount)
    {
        resource -= consumeAmount;
        if(resource < 0)
        {
            this.nature = Nature.EMPTY;
            resource = 0;
            updateView();
        }
    }
    // endregion
}
