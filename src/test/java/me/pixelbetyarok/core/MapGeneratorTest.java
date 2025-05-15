package me.pixelbetyarok.core;

import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Terrain;
import me.pixelbetyarok.world.Tile;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.RepeatedTest;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class MapGeneratorTest {

    private ArrayList<Tile> invokeGenerateEntranceExit(ArrayList<ArrayList<Tile>> tiles) throws Exception {
        Method method = MapGenerator.class.getDeclaredMethod("generateEntranceExit", ArrayList.class);
        method.setAccessible(true);
        @SuppressWarnings("unchecked")
        ArrayList<Tile> result = (ArrayList<Tile>) method.invoke(null, tiles);
        return result;
    }

    private Terrain randomTerrain() {
        Terrain[] terrains = Terrain.values();
        return terrains[(new Random()).nextInt(terrains.length)]   ;
    }

    private ArrayList<ArrayList<Tile>> createTestTiles(int width, int height) {
        ArrayList<ArrayList<Tile>> tiles = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            ArrayList<Tile> row = new ArrayList<>();
            for (int x = 0; x < width; x++) {
                row.add(new Tile(x, y, 0, randomTerrain(), Nature.EMPTY)); // Nature can be anything initially
            }
            tiles.add(row);
        }
        return tiles;
    }

    @Test
    void generateEntranceExit_returnsTwoTiles() throws Exception {
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(10, 10);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);
        assertNotNull(entranceExit);
        assertEquals(2, entranceExit.size(), "Should return exactly two tiles (entrance and exit)");
    }

    @Test
    void generateEntranceExit_returnsDistinctTiles() throws Exception {
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(10, 10);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);
        assertNotNull(entranceExit);
        assertEquals(2, entranceExit.size(), "Should return exactly two tiles (entrance and exit)");
        assertNotSame(entranceExit.get(0), entranceExit.get(1), "Entrance and exit tiles should be distinct objects if map size > 1x1 and they are not forced to be the same tile.");
    }

    @RepeatedTest(10) // Repeat to cover randomness
    void generateEntranceExit_tilesAreOnBorder() throws Exception {
        int width = 10;
        int height = 10;
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(width, height);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);

        Tile entrance = entranceExit.get(0);
        Tile exit = entranceExit.get(1);

        boolean entranceOnBorder = entrance.getPosX() == 0 || entrance.getPosX() == width - 1 || entrance.getPosY() == 0 || entrance.getPosY() == height - 1;
        boolean exitOnBorder = exit.getPosX() == 0 || exit.getPosX() == width - 1 || exit.getPosY() == 0 || exit.getPosY() == height - 1;

        assertTrue(entranceOnBorder, "Entrance tile should be on the border of the map");
        assertTrue(exitOnBorder, "Exit tile should be on the border of the map");
    }

    @Test
    void generateEntranceExit_tilesNatureIsRoad() throws Exception {
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(10, 10);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);

        assertEquals(Nature.ROAD, entranceExit.get(0).getNature(), "Entrance tile nature should be ROAD");
        assertEquals(Nature.ROAD, entranceExit.get(1).getNature(), "Exit tile nature should be ROAD");
    }

    @Test
    void generateEntranceExit_withSmallMap() throws Exception {
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(3, 3);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);
        assertNotNull(entranceExit);
        assertEquals(2, entranceExit.size());

        Tile entrance = entranceExit.get(0);
        Tile exit = entranceExit.get(1);

        boolean entranceOnBorder = entrance.getPosX() == 0 || entrance.getPosX() == 2 || entrance.getPosY() == 0 || entrance.getPosY() == 2;
        boolean exitOnBorder = exit.getPosX() == 0 || exit.getPosX() == 2 || exit.getPosY() == 0 || exit.getPosY() == 2;

        assertTrue(entranceOnBorder, "Entrance tile should be on the border of the small map");
        assertTrue(exitOnBorder, "Exit tile should be on the border of the small map");
        assertEquals(Nature.ROAD, entrance.getNature());
        assertEquals(Nature.ROAD, exit.getNature());
    }

    @Test
    void generateEntranceExit_withLargeMap() throws Exception {
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(100, 100);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);
        assertNotNull(entranceExit);
        assertEquals(2, entranceExit.size());

        Tile entrance = entranceExit.get(0);
        Tile exit = entranceExit.get(1);

        boolean entranceOnBorder = entrance.getPosX() == 0 || entrance.getPosX() == 99 || entrance.getPosY() == 0 || entrance.getPosY() == 99;
        boolean exitOnBorder = exit.getPosX() == 0 || exit.getPosX() == 99 || exit.getPosY() == 0 || exit.getPosY() == 99;

        assertTrue(entranceOnBorder, "Entrance tile should be on the border of the large map");
        assertTrue(exitOnBorder, "Exit tile should be on the border of the large map");
        assertEquals(Nature.ROAD, entrance.getNature());
        assertEquals(Nature.ROAD, exit.getNature());
    }

    @RepeatedTest(20) // Increased repetitions for more thorough check of distinctness
    void generateEntranceExit_ensureDistinctCoordinatesForEntranceAndExit() throws Exception {
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(5, 5); // Small map to increase chance of collision
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);

        Tile entrance = entranceExit.get(0);
        Tile exit = entranceExit.get(1);

        assertFalse(entrance.getPosX() == exit.getPosX() && entrance.getPosY() == exit.getPosY(),
                "Entrance and Exit coordinates must be different. Entrance: (" + entrance.getPosX() + "," + entrance.getPosY() +
                        "), Exit: (" + exit.getPosX() + "," + exit.getPosY() + ")");
    }

    @Test
    void generateEntranceExit_withOneByOneMap() throws Exception {
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(1, 1);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);

        assertNotNull(entranceExit);
        assertEquals(2, entranceExit.size());

        Tile entrance = entranceExit.get(0);
        Tile exit = entranceExit.get(1);

        // For a 1x1 map, entrance and exit must be the same tile (0,0)
        // due to the current implementation placing them on "opposite" sides which coincide.
        assertEquals(0, entrance.getPosX(), "Entrance X should be 0 for 1x1 map");
        assertEquals(0, entrance.getPosY(), "Entrance Y should be 0 for 1x1 map");
        assertEquals(0, exit.getPosX(), "Exit X should be 0 for 1x1 map");
        assertEquals(0, exit.getPosY(), "Exit Y should be 0 for 1x1 map");

        assertSame(tiles.get(0).get(0), entrance, "Entrance should be the tile at (0,0)");
        assertSame(tiles.get(0).get(0), exit, "Exit should be the tile at (0,0)");
        assertEquals(Nature.ROAD, entrance.getNature());
        assertEquals(Nature.ROAD, exit.getNature());
    }

    @RepeatedTest(20) // Repeat to cover randomness of side selection
    void generateEntranceExit_placesOnOppositeSidesOrEdges() throws Exception {
        int width = 7; // Use dimensions > 1
        int height = 7;
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(width, height);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);

        Tile entrance = entranceExit.get(0);
        Tile exit = entranceExit.get(1);

        boolean onOppositeHorizontalEdges = (entrance.getPosY() == 0 && exit.getPosY() == height - 1) ||
                                            (entrance.getPosY() == height - 1 && exit.getPosY() == 0);
        boolean onOppositeVerticalEdges = (entrance.getPosX() == 0 && exit.getPosX() == width - 1) ||
                                          (entrance.getPosX() == width - 1 && exit.getPosX() == 0);

        assertTrue(onOppositeHorizontalEdges || onOppositeVerticalEdges,
                "Entrance and Exit must be on opposite edges. Entrance: (" + entrance.getPosX() + "," + entrance.getPosY() +
                "), Exit: (" + exit.getPosX() + "," + exit.getPosY() + ") for map " + width + "x" + height);
    }

    @RepeatedTest(20) // Covers randomness of side and y-coordinates
    void generateEntranceExit_withOneByNMapCharacteristics() throws Exception {
        int N = 5;
        int width = 1;
        int height = N;
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(width, height);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);

        Tile entrance = entranceExit.get(0);
        Tile exit = entranceExit.get(1);

        assertEquals(0, entrance.getPosX(), "Entrance X should be 0 for 1xN map");
        assertEquals(0, exit.getPosX(), "Exit X should be 0 for 1xN map");

        boolean onOppositeYEnds = (entrance.getPosY() == 0 && exit.getPosY() == height - 1) ||
                                  (entrance.getPosY() == height - 1 && exit.getPosY() == 0);

        boolean onSameXEdgeWithRandomYs = (entrance.getPosX() == 0 && exit.getPosX() == 0); // Always true for width=1

        if (onOppositeYEnds) { // Corresponds to side 0 or 1 in MapGenerator
            if (N > 1) {
                assertNotEquals(entrance.getPosY(), exit.getPosY(), "For 1xN (N>1) map, if on opposite Y ends, Ys must differ.");
            }
        } else if (onSameXEdgeWithRandomYs) { // Corresponds to side 2 or 3 in MapGenerator
            // entranceY and exitY are independently random along the single column. They could be the same.
            assertTrue(entrance.getPosY() >= 0 && entrance.getPosY() < height, "Entrance Y out of bounds");
            assertTrue(exit.getPosY() >= 0 && exit.getPosY() < height, "Exit Y out of bounds");
        } else {
             fail("Unexpected placement for 1xN map. E:(" + entrance.getPosX() + "," + entrance.getPosY() +
                 "), X:(" + exit.getPosX() + "," + exit.getPosY() + ")");
        }
        assertEquals(Nature.ROAD, entrance.getNature());
        assertEquals(Nature.ROAD, exit.getNature());
    }

    @RepeatedTest(20) // Covers randomness of side and x-coordinates
    void generateEntranceExit_withNByOneMapCharacteristics() throws Exception {
        int N = 5;
        int width = N;
        int height = 1;
        ArrayList<ArrayList<Tile>> tiles = createTestTiles(width, height);
        ArrayList<Tile> entranceExit = invokeGenerateEntranceExit(tiles);

        Tile entrance = entranceExit.get(0);
        Tile exit = entranceExit.get(1);

        assertEquals(0, entrance.getPosY(), "Entrance Y should be 0 for Nx1 map");
        assertEquals(0, exit.getPosY(), "Exit Y should be 0 for Nx1 map");

        boolean onOppositeXEnds = (entrance.getPosX() == 0 && exit.getPosX() == width - 1) ||
                                  (entrance.getPosX() == width - 1 && exit.getPosX() == 0);

        boolean onSameYEdgeWithRandomXs = (entrance.getPosY() == 0 && exit.getPosY() == 0); // Always true for height=1

        if (onOppositeXEnds) { // Corresponds to side 2 or 3 in MapGenerator
            if (N > 1) {
                assertNotEquals(entrance.getPosX(), exit.getPosX(), "For Nx1 (N>1) map, if on opposite X ends, Xs must differ.");
            }
        } else if (onSameYEdgeWithRandomXs) { // Corresponds to side 0 or 1 in MapGenerator
            // entranceX and exitX are independently random along the single row. They could be the same.
            assertTrue(entrance.getPosX() >= 0 && entrance.getPosX() < width, "Entrance X out of bounds");
            assertTrue(exit.getPosX() >= 0 && exit.getPosX() < width, "Exit X out of bounds");
        } else {
            fail("Unexpected placement for Nx1 map. E:(" + entrance.getPosX() + "," + entrance.getPosY() +
                 "), X:(" + exit.getPosX() + "," + exit.getPosY() + ")");
        }
        assertEquals(Nature.ROAD, entrance.getNature());
        assertEquals(Nature.ROAD, exit.getNature());
    }
}
