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

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class Jeep extends EntityLogic implements Purchasable {
    // region fields
    private ArrayList<Entity> passengers;
    private ArrayList<Point> route;
    private int maxPassengers;
    // endregion

    // region Constructor
    public Jeep(Point position) {
        super(position);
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
            int index = rand.nextInt(validPaths.size());
            route = validPaths.get(index);
        }
        return route;
    }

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
    private static final Image IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/humans/Ranger.png")).toString());
    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 56;
    }
    // endregion    
}
