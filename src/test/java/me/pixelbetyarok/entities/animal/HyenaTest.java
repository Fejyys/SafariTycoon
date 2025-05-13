package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.core.GameSpeed;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;
import me.pixelbetyarok.world.Terrain;
import me.pixelbetyarok.world.Nature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import javafx.application.Platform;
import javafx.scene.layout.Pane;

import java.lang.reflect.Field;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class HyenaTest {

    @Mock
    private Point mockPosition;
    @Mock
    private Engine mockEngine;
    @Mock
    private GameMenuController mockGameMenuController;
    @Mock
    private Map mockMap;
    @Mock
    private Tile mockTile;
    @Mock
    private Pane mockPane;
    @Mock
    private Group mockGroup;

    private Hyena hyena;

    private MockedStatic<Engine> mockedEngineStatic;
    private MockedStatic<GameMenuController> mockedGameMenuControllerStatic;

    @BeforeAll
    static void beforeAll() {
        try {
            if (!Platform.isFxApplicationThread()) {
                Platform.startup(() -> {
                });
            }
        } catch (IllegalStateException e) {
            // Platform already started
        }
    }

    @BeforeEach
    void setUp() throws NoSuchFieldException, IllegalAccessException {
        mockedEngineStatic = Mockito.mockStatic(Engine.class);
        mockedGameMenuControllerStatic = Mockito.mockStatic(GameMenuController.class);

        mockedEngineStatic.when(Engine::getInstance).thenReturn(mockEngine);
        mockedGameMenuControllerStatic.when(GameMenuController::getInstance).thenReturn(mockGameMenuController);

        when(mockPosition.getX()).thenReturn(1);
        when(mockPosition.getY()).thenReturn(2);

        when(mockEngine.getMap()).thenReturn(mockMap);
        when(mockMap.getTile(any(Point.class))).thenReturn(mockTile);
        when(mockEngine.getGameSpeed()).thenReturn(GameSpeed.HOUR);
        when(mockGameMenuController.getEntityPane()).thenReturn(mockPane);

        // Stub for WeightedAStarPathfinder initialization
        ArrayList<ArrayList<Tile>> tilesSetup = new ArrayList<>();
        ArrayList<Tile> rowSetup = new ArrayList<>();
        Tile entranceTile = new Tile(0, 0, 1.0, Terrain.PLAIN, Nature.ROAD); // Create a concrete Tile
        rowSetup.add(entranceTile); // Add a concrete, non-mock tile to the row
        tilesSetup.add(rowSetup);
        when(mockMap.getTiles()).thenReturn(tilesSetup);
        when(mockMap.getEntrance()).thenReturn(entranceTile); // Ensure getEntrance returns a valid tile

        // Ensure mockTile has coordinates if it's used by the pathfinder directly
        when(mockTile.getPosX()).thenReturn(0);
        when(mockTile.getPosY()).thenReturn(0);
        when(mockTile.getMovementSpeed()).thenReturn(1.0);

        hyena = new Hyena(mockPosition);
        Field groupField = Animal.class.getDeclaredField("group");
        groupField.setAccessible(true);
        groupField.set(hyena, mockGroup);
    }

    @AfterEach
    void tearDown() {
        mockedEngineStatic.close();
        mockedGameMenuControllerStatic.close();
    }

    @Test
    void constructor_initializesCorrectly() throws NoSuchFieldException, IllegalAccessException {
        assertEquals(1, hyena.getTilePosition().getX());
        assertEquals(2, hyena.getTilePosition().getY());
        assertEquals(0, (int) getPrivateField(hyena, "age"));
        assertEquals(400.0, (double) getPrivateField(hyena, "hunger"), 0.01); // Hyena-specific value
        assertEquals(400.0, (double) getPrivateField(hyena, "thirst"), 0.01); // Hyena-specific value
        assertNotNull(getPrivateField(hyena, "group"));
    }

    @Test
    void getMaxAge_returnsCorrectValue() {
        assertEquals(12, hyena.getMaxAge()); // Hyena-specific value
    }

    @Test
    void getSize_returnsCorrectValue() {
        assertEquals(40, hyena.getSize()); // Hyena-specific value
    }

    @Test
    void getSellPrice_returnsCorrectValue() {
        assertEquals(60, hyena.getSellPrice()); // Hyena-specific value
    }

    @Test
    void fromString_returnsHyenaClassForHyenaString() {
        assertEquals(Hyena.class, Hyena.fromString("hyena"));
    }

    @Test
    void fromString_returnsNullForInvalidString() {
        assertNull(Hyena.fromString("lion"));
        assertNull(Hyena.fromString("gepard"));
        assertNull(Hyena.fromString(""));
    }

    @SuppressWarnings("unchecked")
    private <T> T getPrivateField(Object object, String fieldName) throws NoSuchFieldException, IllegalAccessException {
        Field field = Animal.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return (T) field.get(object);
    }
}
