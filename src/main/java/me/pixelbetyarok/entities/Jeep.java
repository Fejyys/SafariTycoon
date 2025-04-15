package me.pixelbetyarok.entities;

import com.almasb.fxgl.core.collection.grid.NeighborDirection;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.pathfinding.CellState;
import com.almasb.fxgl.pathfinding.astar.AStarCell;
import com.almasb.fxgl.pathfinding.astar.AStarGrid;
import com.almasb.fxgl.pathfinding.astar.AStarPathfinder;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.*;

public class Jeep extends EntityLogic implements Purchasable {
    // region fields
    private ArrayList<Tourist> passengers;
    private ArrayList<Point> route;
    private final int maxPassengers = 4;
    // endregion

    // region Constructor
    public Jeep(Point position) {
        super(position);
        passengers = new ArrayList<>();
        this.sightRange = 5;
    }

    @Override
    public void handleSeenEntities(HashSet<EntityLogic> seenEntities) {

        for (EntityLogic entity : seenEntities)
        {
            if(entity instanceof Poacher) ((Poacher) entity).seen();
            if(entity instanceof Jeep || entity instanceof Ranger || entity instanceof Poacher ) continue;
            else
            {
                for(Tourist tourist : passengers)
                {
                    tourist.addAnimal(entity);
                }
            }
        }
    }

    // endregion

    // region functions
    @Override
    protected ArrayList<Point> findPathTo(Point target)
    {
        if (!Engine.getInstance().getValidPaths().contains(route)) {
            ArrayList<ArrayList<Point>> validPaths;
            validPaths = Engine.checkForValidPaths(Engine.getInstance().getMap().getTile(this.getTilePosition()));
            Random rand = new Random();
            if(validPaths.isEmpty())
            {
                Engine.getInstance().removeJeep(this);
                return null;
            }
            int index = rand.nextInt(validPaths.size());
            route = validPaths.get(index);
        }
        return route;
    }
    public void addPassenger(Tourist tourist)
    {
        passengers.add(tourist);
        tourist.setJeep(this);
    }

    public void handleSatisfactions()
    {
        for(Tourist tourist : passengers)
        {
            tourist.handleSatisfaction();
        }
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
    private static final Image IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/jeep/Jeep_f_0_m_0.png")).toString());
    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 56;
    }
    public ArrayList<Tourist> getPassengers() {
        return passengers;
    }
    // endregion    
}
