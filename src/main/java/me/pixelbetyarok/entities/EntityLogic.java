package me.pixelbetyarok.entities;

import com.almasb.fxgl.core.collection.grid.NeighborDirection;
import com.almasb.fxgl.pathfinding.CellState;
import com.almasb.fxgl.pathfinding.astar.AStarCell;
import com.almasb.fxgl.pathfinding.astar.AStarGrid;
import com.almasb.fxgl.pathfinding.astar.AStarPathfinder;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Group;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;
import java.util.List;

public abstract class EntityLogic {
    // region fields
    protected Point position;
    protected ArrayList<Point> pathToTarget;
    protected Point target;
    protected double baseSpeed;
    protected double rotation = Math.random();
    protected transient Pane view;

    // endregion

    // region constructor
    public EntityLogic() {}

    public EntityLogic(Point position) {
        this.position = position;
        this.pathToTarget = new ArrayList<>();
        this.target = null;
        createView();
    }
    // endregion

    // region functions
    public boolean onUpdate(double tpf) {
        return move(tpf);
    }

    protected abstract Image getImage();
    protected abstract int getSize();

    public void createView() {
        view = new Pane();
        ImageView imageView = new ImageView(getImage());
        imageView.setFitWidth(getSize());
        imageView.setFitHeight(getSize());
        imageView.setPreserveRatio(true);
        view.getChildren().add(imageView);
    }

    public Pane getView() {
        return view;
    }

    public void setTarget(Point target) {
        if(this.target == target) return;
        this.target = target;
        if (target != null)
            pathToTarget = findPathTo(target);
    }

    protected ArrayList<Point> findPathTo(Point target) {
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

    protected boolean move(double tpf) {
        Point lastPosition = new Point(position.getX(), position.getY());

        if (pathToTarget != null && !pathToTarget.isEmpty()) {
            Point next = pathToTarget.getFirst();
            Point currentTile = getTilePosition();

            double dx = next.getX() - currentTile.getX();
            double dy = next.getY() - currentTile.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);

            boolean isDiagonal = dx != 0 && dy != 0;
            double diagonalFactor = isDiagonal ? 1 / Math.sqrt(2) : 1.0;

            if (distance < 0.1) {
                pathToTarget.removeFirst();

                if (pathToTarget.isEmpty()) {
                    position.setX(next.getX() * Tile.SIZE);
                    position.setY(next.getY() * Tile.SIZE);
                    return true;
                }

                next = pathToTarget.getFirst();
                dx = next.getX() - currentTile.getX();
                dy = next.getY() - currentTile.getY();
                distance = Math.sqrt(dx * dx + dy * dy);
            }

            double px = position.getX();
            double py = position.getY();

            double moveX = (dx / distance) * baseSpeed * diagonalFactor *
                    Engine.getInstance().getMap().getTiles().get(currentTile.getY()).get(currentTile.getX()).getMovementSpeed() *
                    Engine.getInstance().getGameSpeed().getModifier();

            double moveY = (dy / distance) * baseSpeed * diagonalFactor *
                    Engine.getInstance().getMap().getTiles().get(currentTile.getY()).get(currentTile.getX()).getMovementSpeed() *
                    Engine.getInstance().getGameSpeed().getModifier();

            position.setX((int) (px + moveX));
            position.setY((int) (py + moveY));
        }
        this.view.setTranslateX(position.getX());
        this.view.setTranslateY(position.getY());
        rotation = Math.toDegrees(lastPosition.angleTo(position) - Math.PI / 2);
        this.view.setRotate(rotation);
        return false;
    }

    public Point getTilePosition() {
        return new Point(this.position.getX() / Tile.SIZE, this.position.getY() / Tile.SIZE);
    }

    // endregion
    public Group getGroup() {throw new UnsupportedOperationException("Not implemented");}

    public boolean handleNeeds() { throw new UnsupportedOperationException("Not implemented"); }
    public boolean increaseAge() { throw new UnsupportedOperationException("Not implemented"); }

    // endregion
}
