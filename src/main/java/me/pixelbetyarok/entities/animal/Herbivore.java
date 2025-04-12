package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.core.Engine;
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
        checkForFood();
        return super.onUpdate(tpf);

    }

    protected void checkForFood() {
        ArrayList<ArrayList<Tile>> map = Engine.getInstance().getMap().getTiles();
        int width = map.getFirst().size();
        int height = map.size();

        int tileX = position.getX() / 64;
        int tileY = position.getY() / 64;

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;

                int nx = tileX + dx;
                int ny = tileY + dy;

                if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                    Tile tile = map.get(ny).get(nx);
                    Nature nature = tile.getNature();

                    if (nature == Nature.GRASS || nature == Nature.BUSH || nature == Nature.TREE) {
                        getGroup().rememberFood(new Point(nx, ny));
                    }
                }
            }
        }
    }
    @Override
    public boolean eat(double tpf) {
        if(this.hunger >= 200)
        {
            this.hunger = 200;
            return true;
        }
        if(Engine.getInstance().getMap().getTile(target).getNature() != Nature.BUSH && Engine.getInstance().getMap().getTile(target).getNature() != Nature.TREE && Engine.getInstance().getMap().getTile(target).getNature() != Nature.GRASS)
        {
            group.act(Decision.HUNGER); //If the last known food spot was edited out, look for second.
            return false;
        }
        double consumeAmount = 6*tpf*Engine.getInstance().getGameSpeed().getModifier();
        this.hunger += consumeAmount;
        Engine.getInstance().getMap().getTile(target).drainResource(consumeAmount);

        return false;
    }
    // endregion
}
