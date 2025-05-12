package me.pixelbetyarok.entities.animal;

import com.sun.source.tree.Tree;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;

public abstract class Herbivore extends Animal {

    // region fields
    // endregion

    public Herbivore(Point position) {
        super(position);
    }
    // region functions
    @Override
    public boolean onUpdate(double tpf) {
        return super.onUpdate(tpf);

    }

    public void handleTile(Tile tile)
    {
        super.handleTile(tile);
        if(tile.getNature() == Nature.TREE || tile.getNature() == Nature.BUSH || tile.getNature() == Nature.GRASS)
        {
            getGroup().rememberFood(new Point(tile.getPosX(), tile.getPosY()));
        }
    }

    @Override
    protected void handleOpposing(EntityLogic entity) {
        if(entity instanceof Carnivore)
        {
            Point entpos = entity.getTilePosition();
            Point dist = entpos.directionTo(this.getTilePosition());
            Point dest = entpos.add(Point.negate(dist));
            group.flee(dest);
        }
    }

    @Override
    public boolean eat(double tpf) {
        if(this.hunger >= maxNeeds)
        {
            this.hunger = maxNeeds;
            return true;
        }
        if(Engine.getInstance().getMap().getTile(target).getNature() != Nature.BUSH && Engine.getInstance().getMap().getTile(target).getNature() != Nature.TREE && Engine.getInstance().getMap().getTile(target).getNature() != Nature.GRASS)
        {
            group.act(Decision.HUNGER); //If the last known food spot was edited out, look for second.
            return false;
        }
        double consumeAmount = maxNeeds*tpf*Engine.getInstance().getGameSpeed().getModifier();
        this.hunger += consumeAmount;
        Engine.getInstance().getMap().getTile(target).drainResource(consumeAmount);

        return false;
    }

    @Override
    public Decision getFoodDecision()
    {
        return Decision.HUNGER;
    }
    // endregion
}
