package me.pixelbetyarok.core;

import com.almasb.fxgl.core.math.FXGLMath;
import me.pixelbetyarok.world.*;

import java.util.ArrayList;
import java.util.Random;

public class MapGenerator {

    private static final double NOISEMAP_OFFSET_SCALE = 100;
    private static final double NOISEMAP_SCALE = 0.1;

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
                if(0.91 < natureSample && natureSample < 0.92) {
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
        return new Map(tiles);
    }

    private static void simulateRivers(ArrayList<ArrayList<Tile>> tiles, ArrayList<Point> sources) {
        // TODO: implement river simulation
    }
}
