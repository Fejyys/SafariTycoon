package me.pixelbetyarok.entities;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;

public class Jeep extends EntityLogic implements Purchasable {
    // region fields
    private ArrayList<Entity> passengers;
    private int maxPassengers;
    // endregion

    // region Constructor
    public Jeep(Point position) {
        super(position);
    }
    // endregion

    // region functions
    private void moveToEntrance() {
        setTarget(new Point(
                Engine.getInstance().getMap().getEntrance().getPosX() / Tile.SIZE,
                Engine.getInstance().getMap().getEntrance().getPosY() / Tile.SIZE
                )
        );
    }

    private void moveToExit() {
        setTarget(new Point(
                        Engine.getInstance().getMap().getExit().getPosX() / Tile.SIZE,
                        Engine.getInstance().getMap().getExit().getPosY() / Tile.SIZE
                )
        );
    }

    public void spawnTourist() {
        this.passengers.add(FXGL.entityBuilder()
                .at(this.position.getX(), this.position.getY())
                .view(new Rectangle(20, 20, Color.BEIGE))
                .build()
        );
    }
    // endregion
    
    // region Purchasable
    @Override
    public void buy() {
        // TODO: implement buy
    }

    @Override
    public void sell() {
        // TODO: implement sell
    }
    // endregion

    // region Getters and Setters
    // TODO: Add getters and setters
    // endregion    
}
