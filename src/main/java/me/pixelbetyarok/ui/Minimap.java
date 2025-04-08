package me.pixelbetyarok.ui;

import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Terrain;
import me.pixelbetyarok.world.Nature;

import java.util.HashMap;

public class Minimap {

    private static final double TILE_SIZE = 200/Engine.MAP_HEIGHT;
    private HashMap<TerrainNatureKey, Color> terrainNatureColors;

    public Minimap() {
        terrainNatureColors = new HashMap<>();
        initializeColorMap();
    }

    // Initialize color mapping for terrain-nature combinations
    private void initializeColorMap() {
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.EMPTY), Color.LIGHTGREY);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.GRASS), Color.GREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.BUSH), Color.LIGHTGREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.TREE), Color.FORESTGREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.WATER), Color.BLUE);

        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.EMPTY), Color.LIGHTGOLDENRODYELLOW);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.GRASS), Color.YELLOW);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.BUSH), Color.GREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.TREE), Color.DARKGREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.WATER), Color.CYAN);

        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.EMPTY), Color.DARKGREY);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.GRASS), Color.SADDLEBROWN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.BUSH), Color.OLIVEDRAB);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.TREE), Color.DARKOLIVEGREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.WATER), Color.TEAL);

        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.ROAD), Color.BLACK);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.ROAD), Color.BLACK);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.ROAD), Color.BLACK);
    }

    public GridPane renderMinimap(Map map) {
        GridPane minimapPane = new GridPane();

        for (int y = 0; y < Engine.MAP_HEIGHT; y++) {
            for (int x = 0; x < Engine.MAP_WIDTH; x++) {
                Terrain terrain = map.getTiles().get(y).get(x).getTerrain();
                Nature nature = map.getTiles().get(y).get(x).getNature();
                Rectangle rect = new Rectangle(TILE_SIZE, TILE_SIZE);
                TerrainNatureKey key = new TerrainNatureKey(terrain, nature);
                rect.setFill(terrainNatureColors.get(key));
                minimapPane.add(rect, x, y);

            }
        }

        return minimapPane;
    }

    // Helper class to represent a unique combination of Terrain and Nature
    private static class TerrainNatureKey {
        private Terrain terrain;
        private Nature nature;

        public TerrainNatureKey(Terrain terrain, Nature nature) {
            this.terrain = terrain;
            this.nature = nature;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            TerrainNatureKey that = (TerrainNatureKey) obj;
            return terrain == that.terrain && nature == that.nature;
        }

        @Override
        public int hashCode() {
            return 31 * terrain.hashCode() + nature.hashCode();
        }
    }
}
