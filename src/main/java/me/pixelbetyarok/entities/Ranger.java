package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Point;

import java.util.HashSet;
import java.util.Objects;

public class Ranger extends EntityLogic implements Purchasable {
    // region fields
    private int salary;
    // TODO: Add fields
    // endregion

    // region Constructor
    public Ranger(Point position) {
        super(position);
        baseSpeed = 1.0;
    }
    // endregion

    // region functions
    public void patrol() {
        // TODO: Implement patrol
    }

    private void leaveIfNoSalary() {
        // TODO: Implement leaveIfNoSalary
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

    @Override
    public boolean onUpdate(double tpf)
    {

        if(super.onUpdate(tpf))
        {
            setTarget(Point.randPoint());
        }
        return false;
    }

    @Override
    public void handleSeenEntities(HashSet<EntityLogic> seenEntities) {
        super.handleSeenEntities(seenEntities);
        for (EntityLogic entity : seenEntities)
        {
            if(entity instanceof Poacher)
                ((Poacher) entity).seen();
        }
    }

    // endregion

    // region Getters and Setters
    private static final Image IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/humans/Ranger.png")).toString());
    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 32;
    }
    // endregion
}
