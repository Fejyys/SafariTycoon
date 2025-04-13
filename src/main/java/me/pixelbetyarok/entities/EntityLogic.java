package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Group;
import me.pixelbetyarok.util.WeightedAStarPathfinder;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public abstract class EntityLogic {
    // region fields
    protected Point position;
    protected ArrayList<Point> pathToTarget;
    protected Point target;
    protected double posX;
    protected double posY;
    protected int sightRange;
    protected double baseSpeed;
    protected double rotation = Math.random();
    protected transient Pane view;
    protected Point lastTile;
    protected HashSet<EntityLogic> inSight;
    // endregion

    // region constructor
    public EntityLogic() {}

    public EntityLogic(Point position) {
        this.position = position;
        Engine.getInstance().getMap().getTile(position).addEntity(this);

        this.posX = position.getX() * Tile.SIZE;
        this.posY = position.getY() * Tile.SIZE;
        this.pathToTarget = new ArrayList<>();
        this.sightRange = 2;
        this.target = null;
        lastTile = new Point(0, 0);
        createView();
    }
    // endregion

    // region functions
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

    public boolean onUpdate(double tpf)
    {
        see(sightRange+Engine.getInstance().getMap().getTile(position).getViewRange());
        return move(tpf);
    }

    protected void see(int radius)
    {
        HashSet<EntityLogic> seenEntities = new HashSet<>();
        for(int x = -radius; x <= radius; x++)
        {
            for(int y = -radius; y <= radius; y++)
            {
                if(x+position.getX() >= 0 && y+position.getY() >= 0 && x+position.getX() < Engine.MAP_WIDTH && y+position.getY() < Engine.MAP_HEIGHT)
                {

                    seenEntities.addAll(Engine.getInstance().getMap().getTile(new Point(x+position.getX(),y+position.getY())).getEntities());
                    //Entity specific instructions.
                }
            }
        }
        seenEntities.remove(this);
        inSight = seenEntities;
    }

    public void setTarget(Point target) {
        if (this.target == target) return;

        ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
        int mapHeight = tiles.size();
        int mapWidth = tiles.getFirst().size();

        Tile targetTile = tiles.get(target.getY()).get(target.getX());

        if (targetTile.getNature() == Nature.WATER) {
            Point best = null;
            double bestDistance = Double.MAX_VALUE;

            for (int dy = -1; dy <= 1; dy++) {
                for (int dx = -1; dx <= 1; dx++) {
                    if (dx == 0 && dy == 0) continue;

                    int nx = target.getX() + dx;
                    int ny = target.getY() + dy;

                    if (nx >= 0 && nx < mapWidth && ny >= 0 && ny < mapHeight) {
                        Tile neighbor = tiles.get(ny).get(nx);
                        if (neighbor.getNature() != Nature.WATER && neighbor.getMovementSpeed() > 0.0) {
                            double dist = Math.hypot(
                                    position.getX() - nx,
                                    position.getY() - ny
                            );
                            if (dist < bestDistance) {
                                best = new Point(nx, ny);
                                bestDistance = dist;
                            }
                        }
                    }
                }
            }

            if (best != null) {
                this.target = best;
                this.pathToTarget = findPathTo(this.target);
            } else {
                this.target = null;
                this.pathToTarget.clear();
            }

            return;
        }

        this.target = target;
        this.pathToTarget = findPathTo(target);
    }


    protected ArrayList<Point> findPathTo(Point target) {
        ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
        WeightedAStarPathfinder pathfinder = new WeightedAStarPathfinder(tiles);

        List<Point> result = pathfinder.findPath(
                position.getX(),
                position.getY(),
                target.getX(),
                target.getY()
        );

        return new ArrayList<>(result);
    }

    protected boolean move(double tpf) {
        if (pathToTarget != null && !pathToTarget.isEmpty()) {
            Point next = pathToTarget.getFirst();

            double targetX = next.getX() * Tile.SIZE;
            double targetY = next.getY() * Tile.SIZE;

            double dx = targetX - posX;
            double dy = targetY - posY;
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance < 2.0) {
                posX = targetX;
                posY = targetY;
                position.setX((int) (posX / Tile.SIZE)); // tile X
                position.setY((int) (posY / Tile.SIZE)); // tile Y
                pathToTarget.removeFirst();
                return pathToTarget.isEmpty();
            }

            int tileX = (int) (posX / Tile.SIZE);
            int tileY = (int) (posY / Tile.SIZE);
            if (lastTile.getX() != tileX || lastTile.getY() != tileY) {
                Engine.getInstance().getMap().getTile(new Point(lastTile.getX(), lastTile.getY())).removeEntity(this);
                lastTile.setX(tileX);
                lastTile.setY(tileY);
                Engine.getInstance().getMap().getTile(new Point(lastTile.getX(), lastTile.getY())).addEntity(this);

            }
            Tile currentTile = Engine.getInstance().getMap().getTiles().get(tileY).get(tileX);

            boolean isDiagonal = dx != 0 && dy != 0;
            double diagonalFactor = isDiagonal ? 1 / Math.sqrt(2) : 1.0;

            double moveX = (dx / distance) * baseSpeed * diagonalFactor *
                    currentTile.getMovementSpeed() *
                    Engine.getInstance().getGameSpeed().getModifier();

            double moveY = (dy / distance) * baseSpeed * diagonalFactor *
                    currentTile.getMovementSpeed() *
                    Engine.getInstance().getGameSpeed().getModifier();

            posX += moveX;
            posY += moveY;

            position.setX((int) (posX / Tile.SIZE));
            position.setY((int) (posY / Tile.SIZE));

            view.setTranslateX(posX);
            view.setTranslateY(posY);
            rotation = Math.toDegrees(Math.atan2(dy, dx)) - 90;
            view.setRotate(rotation);
        }

        return false;
    }

    public Point getTilePosition() {
        return new Point(position.getX(), position.getY());
    }

    // endregion
    public Group getGroup() {throw new UnsupportedOperationException("Not implemented");}

    public boolean handleNeeds() { throw new UnsupportedOperationException("Not implemented"); }
    public boolean increaseAge() { throw new UnsupportedOperationException("Not implemented"); }
}