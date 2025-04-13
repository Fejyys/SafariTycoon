package me.pixelbetyarok.core;

import com.almasb.fxgl.core.math.FXGLMath;
import me.pixelbetyarok.world.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class MapGenerator {

    private static final double NOISEMAP_OFFSET_SCALE = 100;
    private static final double NOISEMAP_SCALE = 0.1;
    private static final ArrayList<Point> DIRECTION = new ArrayList<>(Arrays.asList(
            new Point(0, -1),
            new Point(1, 0),
            new Point(0, 1),
            new Point(-1, 0)
    ));

    private MapGenerator() {}

    private static Terrain getTileTerrain(double sample) {
        if (sample > 0.8) return Terrain.MOUNTAIN;
        if (sample > 0.55) return Terrain.HILL;
        return Terrain.PLAIN;
    }

    private static Nature getTileNature(double sample) {
        if (sample > 0.9) return Nature.WATER;
        if (sample > 0.8) return Nature.TREE;
        if (sample > 0.7) return Nature.BUSH;
        if (sample > 0.5) return Nature.GRASS;
        return Nature.EMPTY;
    }

    public static Map generateMap(long seed, int width, int height) {
        Random random = FXGLMath.getRandom(seed);
        double terrainOffsetY = random.nextDouble() * NOISEMAP_OFFSET_SCALE;
        double terrainOffsetX = random.nextDouble() * NOISEMAP_OFFSET_SCALE;
        double natureOffsetX = random.nextDouble() * NOISEMAP_OFFSET_SCALE;
        double natureOffsetY = random.nextDouble() * NOISEMAP_OFFSET_SCALE;
        ArrayList<ArrayList<Tile>> tiles = new ArrayList<>();
        ArrayList<Point> sources = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            ArrayList<Tile> row = new ArrayList<>();
            for (int x = 0; x < width; x++) {
                double terrainSample = (FXGLMath.noise2D(x * NOISEMAP_SCALE + terrainOffsetX, y * NOISEMAP_SCALE + terrainOffsetY) + 1) / 2;
                double natureSample = (FXGLMath.noise2D(x * NOISEMAP_SCALE + natureOffsetX, y * NOISEMAP_SCALE + natureOffsetY) + 1) / 2;
                if(0.91 < natureSample && natureSample < 0.95) {
                    sources.add(new Point(x, y));
                }
                Terrain terrain = getTileTerrain(terrainSample);
                Nature nature = getTileNature(natureSample);
                double tileHeight = terrainSample * 150;
                Tile tile = new Tile(x, y, tileHeight, terrain, nature);
                row.add(tile);
            }
            tiles.add(row);
        }
        simulateRivers(tiles, sources);
        ArrayList<Tile> entranceExit = generateEntranceExit(tiles);
        Map map = new Map(tiles);
        map.setEntrance(entranceExit.getFirst());
        map.setExit(entranceExit.getLast());
        return map;
    }

    private static void simulateRivers(ArrayList<ArrayList<Tile>> tiles, ArrayList<Point> sources) {
        int height = tiles.size();
        int width = tiles.getFirst().size();

        for (Point source : sources) {
            int x = source.getX();
            int y = source.getY();

            double riverWidth = 1.0;

            while (true) {
                Tile current = tiles.get(y).get(x);

                int halfWidth = (int) riverWidth / 2;
                for (int dy = -halfWidth; dy <= halfWidth; dy++) {
                    for (int dx = -halfWidth; dx <= halfWidth; dx++) {
                        int nx = x + dx;
                        int ny = y + dy;
                        if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                            tiles.get(ny).get(nx).setNature(Nature.WATER);
                            current.updateView();
                            System.out.println("updateView river");
                        }
                    }
                }

                double currentHeight = current.getHeight();
                int nextX = x;
                int nextY = y;
                double maxDrop = 0;

                for (Point dir : DIRECTION) {
                    int nx = x + dir.getX();
                    int ny = y + dir.getY();

                    if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                        Tile neighbor = tiles.get(ny).get(nx);
                        double drop = currentHeight - neighbor.getHeight();
                        if (drop > maxDrop) {
                            maxDrop = drop;
                            nextX = nx;
                            nextY = ny;
                        }
                    }
                }

                if (maxDrop <= 0 || (nextX == x && nextY == y)) {
                    break;
                }

                riverWidth = Math.min(riverWidth + 0.15, 5.0);
                x = nextX;
                y = nextY;
            }
        }
    }

    private static ArrayList<Tile> generateEntranceExit(ArrayList<ArrayList<Tile>> tiles) {
        Random random = new Random();
        int height = tiles.size();
        int width = tiles.getFirst().size();

        int side = random.nextInt(4);
        int entranceX = 0, entranceY = 0, exitX = 0, exitY = 0;

        switch (side) {
            case 0:
                entranceX = random.nextInt(width);
                exitX = random.nextInt(width);
                exitY = height - 1;
                break;
            case 1:
                entranceX = random.nextInt(width);
                entranceY = height - 1;
                exitX = random.nextInt(width);
                break;
            case 2:
                entranceY = random.nextInt(height);
                exitX = width - 1;
                exitY = random.nextInt(height);
                break;
            case 3:
                entranceX = width - 1;
                entranceY = random.nextInt(height);
                exitY = random.nextInt(height);
                break;
        }

        tiles.get(entranceY).get(entranceX).setNature(Nature.ROAD);
        tiles.get(entranceY).get(entranceX).setUnmodifiable();
        tiles.get(entranceY).get(entranceX).updateView();
        System.out.println("updateView entrance");
        tiles.get(exitY).get(exitX).setNature(Nature.ROAD);
        tiles.get(exitY).get(exitX).setUnmodifiable();
        tiles.get(exitY).get(exitX).updateView();
        System.out.println("updateView exit");

        return new ArrayList<>(Arrays.asList(
                tiles.get(entranceY).get(entranceX),
                tiles.get(exitY).get(exitX)
        ));
    }
}
