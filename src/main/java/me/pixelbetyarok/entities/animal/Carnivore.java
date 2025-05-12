package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.world.Point;

public abstract class Carnivore extends Animal {
    // region fields
    // endregion

    public Carnivore(Point position) {
        super(position);
    }


    // region functions
    @Override
    protected void handleOpposing(EntityLogic entity) {
        if(entity instanceof Herbivore && hunger < 300)
        {
            group.designateHuntTarget((Herbivore) entity);
         if(entity.distanceTo(this) < 6)
         {
             group.caught(entity);
         }
        }
    }
    public static Class<? extends Carnivore> fromString(String string)
    {
        return null;
    };

    @Override
    public Decision getFoodDecision()
    {
        return Decision.HUNT;
    }
    // endregion
}
