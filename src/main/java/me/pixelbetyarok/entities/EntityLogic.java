package me.pixelbetyarok.entities;

import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.pathfinding.CellState;
import com.almasb.fxgl.pathfinding.astar.AStarCell;
import com.almasb.fxgl.pathfinding.astar.AStarGrid;
import com.almasb.fxgl.pathfinding.astar.AStarPathfinder;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;
import java.util.List;

public abstract class EntityLogic {
    // region fields
    protected Point position;
    private ArrayList<Point> pathToTarget;
    private Point target;

    protected double baseSpeed;
    protected Entity entity;
    // endregion

    // region constructor
    public EntityLogic() {}

    public EntityLogic(Point position) {
        this.position = position;
        this.pathToTarget = new ArrayList<>();
        this.target = null;
    }
    // endregion

    // region functions
    public void update(double tpf) {
        move(tpf);
    }

    public void bindEntity(Entity entity) {
        this.entity = entity;
    }

    public void setTarget(Point target) {
        this.target = target;
        if (target != null)
            pathToTarget = findPathTo(target);
    }

    private ArrayList<Point> findPathTo(Point target) {
        ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
        int width = tiles.getFirst().size();
        int height = tiles.size();

        AStarGrid grid = new AStarGrid(width, height);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Tile tile = tiles.get(y).get(x);
                if (tile.getNature() == Nature.WATER)
                    grid.set(x, y, new AStarCell(x, y, CellState.NOT_WALKABLE));
            }
        }
        AStarPathfinder<AStarCell> pathfinder = new AStarPathfinder<>(grid);

        List<AStarCell> result = pathfinder.findPath(position.getX() / Tile.SIZE, position.getY() / Tile.SIZE, target.getX(), target.getY());

        ArrayList<Point> path = new ArrayList<>();
        for (AStarCell cell : result) {
            path.add(new Point(cell.getX(), cell.getY()));
        }

        return path;
    }

    public void move(double tpf) {

        Point tilePosition = getTilePosition();
        double dx = target.getX() - tilePosition.getX();
        double dy = target.getY() - tilePosition.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        if (distance < 0.1) {
            position.setX(target.getX());
            position.setY(target.getY());
            return;
        }

        double effectiveSpeed = baseSpeed *
                Engine.getInstance().getMap().getTiles().get(tilePosition.getY()).get(tilePosition.getX()).getMovementSpeed() *
                Engine.getInstance().getGameSpeed().getModifier();
        position.setX((int) (position.getX() + (dx / distance) * effectiveSpeed));
        position.setY((int) (position.getY() + (dy / distance) * effectiveSpeed));
        this.entity.setX(position.getX());
        this.entity.setY(position.getY());
    }

    public Point getTilePosition() {
        return new Point(this.position.getX() / Tile.SIZE, this.position.getY() / Tile.SIZE);
    }
    // endregion
}
