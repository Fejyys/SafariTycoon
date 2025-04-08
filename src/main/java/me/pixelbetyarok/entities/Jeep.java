package me.pixelbetyarok.entities;

import com.almasb.fxgl.core.collection.grid.NeighborDirection;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.pathfinding.CellState;
import com.almasb.fxgl.pathfinding.astar.AStarCell;
import com.almasb.fxgl.pathfinding.astar.AStarGrid;
import com.almasb.fxgl.pathfinding.astar.AStarPathfinder;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;
import java.util.List;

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
    @Override
    protected ArrayList<Point> findPathTo(Point target) {
        ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
        int width = tiles.getFirst().size();
        int height = tiles.size();

        AStarGrid grid = new AStarGrid(width, height);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Tile tile = tiles.get(y).get(x);
                if (tile.getNature() != Nature.ROAD)
                    grid.set(x, y, new AStarCell(x, y, CellState.NOT_WALKABLE));
            }
        }
        AStarPathfinder<AStarCell> pathfinder = new AStarPathfinder<>(grid);

        List<AStarCell> result = pathfinder.findPath(
                position.getX() / Tile.SIZE,
                position.getY() / Tile.SIZE,
                target.getX(),
                target.getY(),
                NeighborDirection.EIGHT_DIRECTIONS
        );
        ArrayList<Point> path = new ArrayList<>();
        for (AStarCell cell : result) {
            path.add(new Point(cell.getX(), cell.getY()));
        }

        return path;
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
    // TODO: Add getters and setters
    // endregion    
}
