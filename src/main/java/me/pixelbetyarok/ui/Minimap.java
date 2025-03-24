package me.pixelbetyarok.ui;

import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.core.minimap.MinimapSampler;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Terrain;
import me.pixelbetyarok.world.Nature;

import java.util.HashMap;
import java.util.ArrayList;

public class Minimap {

    private static final int TILE_SIZE = 356/Engine.MAP_WIDTH; // Size for the minimap tiles
    private HashMap<TerrainNatureKey, Color> terrainNatureColors;

    public Minimap() {
        terrainNatureColors = new HashMap<>();
        initializeColorMap();
    }

    // Initialize color mapping for terrain-nature combinations
    private void initializeColorMap() {
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.EMPTY), Color.WHITE);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.GRASS), Color.GREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.BUSH), Color.DARKGREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.TREE), Color.FORESTGREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.PLAIN, Nature.WATER), Color.BLUE);

        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.EMPTY), Color.LIGHTYELLOW);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.GRASS), Color.YELLOW);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.BUSH), Color.DARKOLIVEGREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.TREE), Color.DARKGREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.HILL, Nature.WATER), Color.CYAN);

        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.EMPTY), Color.GRAY);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.GRASS), Color.SADDLEBROWN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.BUSH), Color.OLIVEDRAB);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.TREE), Color.DARKOLIVEGREEN);
        terrainNatureColors.put(new TerrainNatureKey(Terrain.MOUNTAIN, Nature.WATER), Color.TEAL);
    }

    // Render the minimap based on the map data
    public GridPane renderMinimap(Map map) {
        GridPane minimapPane = new GridPane();

        // Get the terrain and nature information from the MinimapSampler
        ArrayList<ArrayList<Terrain>> terrainData = MinimapSampler.terrains(map, Engine.MAP_WIDTH, Engine.MAP_HEIGHT);
        ArrayList<ArrayList<Nature>> natureData = MinimapSampler.natures(map, Engine.MAP_WIDTH, Engine.MAP_HEIGHT);

        for (int y = 0; y < terrainData.size(); y++) {
            for (int x = 0; x < terrainData.get(y).size(); x++) {
                Terrain terrain = terrainData.get(y).get(x);
                Nature nature = natureData.get(y).get(x);
                Rectangle rect = new Rectangle(TILE_SIZE, TILE_SIZE);
                TerrainNatureKey key = new TerrainNatureKey(terrain, nature);
                rect.setFill(terrainNatureColors.get(key));

                // Position the tile on the minimap
                minimapPane.add(rect, x, y); // Use add() with grid positioning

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
