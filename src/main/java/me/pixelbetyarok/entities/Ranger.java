package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Hyena;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.entities.animal.Lion;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.world.Point;

import java.util.HashSet;
import java.util.Objects;


public class Ranger extends EntityLogic implements Purchasable {
    // region fields
    private static final int salary = 50;
    private Class<? extends EntityLogic> targetType;
    private EntityLogic target;
    private double aimTime;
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

    public void createView()
    {
        super.createView();
        getView().addEventHandler(MouseEvent.MOUSE_CLICKED, e ->
        {
            CursorOption huntedType = GameMenuController.getInstance().getCursorBehaviour();
            switch(huntedType){
                case HYENA ->
                {
                    targetType = Hyena.class;
                }
                case LION ->
                {
                    targetType = Lion.class;
                }
                case GEPARD ->
                {
                    targetType = Gepard.class;
                }
                case REMOVE ->
                {
                    Engine.getInstance().removeRanger(this);
                    Engine.getInstance().despawn(this);
                }
                default ->
                {
                    targetType = null;
                }
            }
            if(!(this.target instanceof Poacher))
            {
                this.target = null;
            }
        });
    }
    @Override
    public boolean onUpdate(double tpf)
    {

        if(super.onUpdate(tpf))
        {
            setTarget(Point.randPoint());
        }
        aimTime -= tpf;
        return false;
    }

    @Override
    public void handleSeenEntities(HashSet<EntityLogic> seenEntities) {
        super.handleSeenEntities(seenEntities);
        if(target != null && seenEntities.contains(target) && aimTime < 0 && target.isAlive())
        {
            target.die();
            Engine.getInstance().getMoney().changeMoney(100);
            target = null;
        }
        else if(!seenEntities.contains(target))
        {
            target = null;
        }
        for (EntityLogic entity : seenEntities)
        {
            if(entity instanceof Poacher)
            {
                ((Poacher) entity).seen();
                if(target == null)
                {
                    this.target = entity;
                    aimTime = 1.5;
                }
            }
            if(targetType != null && entity.getClass() == targetType && this.target == null)
            {
                this.target = entity;
                aimTime = 1.5;
            }
        }
    }

    // endregion

    // region Getters and Setters
    public static int getSalary()
    {
        return salary*Engine.getInstance().getDifficulty().getModifier();
    }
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
