package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Hyena;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.entities.animal.Lion;
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.world.Point;

import java.util.HashSet;
import java.util.Objects;


public class Ranger extends EntityLogic {
    // region fields
    private static final int SALARY = 50;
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
        return SALARY * Engine.getInstance().getDifficulty().getModifier();
    }

    private static Image IMAGE; // Made non-final
    static {
        try {
            IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/humans/Ranger.png")).toString());
        } catch (RuntimeException e) {
            if (e.getMessage() != null && (e.getMessage().contains("Internal graphics not initialized yet") || e.getMessage().contains("Toolkit not initialized"))) {
                IMAGE = null;
            } else {
                throw e;
            }
        } catch (NoClassDefFoundError e) {
            // JavaFX classes not found, set image to null
            IMAGE = null;
        } catch (ExceptionInInitializerError e) {
            // Error during JavaFX static initialization, set image to null
            IMAGE = null;
        }
    }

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
