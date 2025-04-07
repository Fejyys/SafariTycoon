package me.pixelbetyarok.entities;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Point;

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
        // TODO: Implement moveToEntrance
    }

    private void moveToExit() {
        // TODO: Implement moveToExit
    }

    public void spawnTourist() {
        this.passengers.add(FXGL.entityBuilder()
                .at(this.position.getX(), this.position.getY())
                .view(new Rectangle(20, 20, Color.BEIGE))
                .buildAndAttach()
        );
    }

    @Override
    public void update(double tpf) {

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
