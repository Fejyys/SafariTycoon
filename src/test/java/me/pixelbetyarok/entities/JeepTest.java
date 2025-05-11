package me.pixelbetyarok.entities;

import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.ui.GameMenuController; // Corrected import
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import javafx.application.Platform;

import java.util.ArrayList;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JeepTest {

    @Mock
    private Point mockPosition;
    @Mock
    private Point mockTargetPoint; // Added for findPathTo tests
    @Mock
    private Tourist mockTourist1;
    @Mock
    private Tourist mockTourist2;
    @Mock
    private Engine mockEngine;
    @Mock
    private Map mockMap;
    @Mock
    private Tile mockTile;
    @Mock
    private GameMenuController mockGameMenuController;

    private Jeep jeep;

    private MockedStatic<Engine> mockedEngineStatic;
    private MockedStatic<GameMenuController> mockedGameMenuControllerStatic;

    private static boolean jfxPlatformInitialized = false;

    private ArrayList<ArrayList<Point>> mockValidPathList; // For findPathTo

    @BeforeAll
    static void initJfxRuntime() {
        if (!jfxPlatformInitialized) {
            try {
                System.out.println("JeepTest: Attempting JavaFX Platform.startup()...");
                Platform.startup(() -> {
                    // This runnable is executed on the JavaFX Application Thread when the platform
                    // is ready.
                    System.out.println("JeepTest: JavaFX Platform started up.");
                });
                jfxPlatformInitialized = true;
                System.out.println("JeepTest: JavaFX Platform.startup() called and marked as initialized.");
            } catch (IllegalStateException e) {
                // Platform already started, which is fine.
                System.err.println(
                        "JeepTest: JavaFX Platform initialization issue (likely already started): " + e.getMessage());
                jfxPlatformInitialized = true; // Mark as initialized as it's running.
            } catch (Throwable t) {
                System.err
                        .println("JeepTest: Unexpected error during JavaFX Platform initialization: " + t.getMessage());
                t.printStackTrace();
                // jfxPlatformInitialized remains false, tests relying on it might fail.
            }
        } else {
            System.out.println("JeepTest: JavaFX Platform already marked as initialized.");
        }
    }

    @BeforeEach
    void setUp() {
        mockedEngineStatic = Mockito.mockStatic(Engine.class);
        mockedGameMenuControllerStatic = Mockito.mockStatic(GameMenuController.class);

        mockedEngineStatic.when(Engine::getInstance).thenReturn(mockEngine);
        mockedGameMenuControllerStatic.when(GameMenuController::getInstance).thenReturn(mockGameMenuController);

        lenient().when(mockPosition.getX()).thenReturn(3); // Stub for X
        lenient().when(mockPosition.getY()).thenReturn(4); // Stub for Y

        lenient().when(mockTargetPoint.getX()).thenReturn(10); // Stub for target X
        lenient().when(mockTargetPoint.getY()).thenReturn(12); // Stub for target Y

        when(mockEngine.getMap()).thenReturn(mockMap);
        when(mockMap.getTile(any(Point.class))).thenReturn(mockTile);
        // when(mockTile.getPosition()).thenReturn(mockPosition); // Removed this, as it
        // caused a compile error and might be unnecessary

        // Ensure Jeep class is loaded, which triggers its static initializer for IMAGE
        // This happens when `new Jeep()` is called.
        jeep = new Jeep(mockPosition);

        // Setup for findPathTo tests
        mockValidPathList = new ArrayList<>();
        ArrayList<Point> path = new ArrayList<>();
        path.add(new Point(1, 1)); // Dummy path
        path.add(mockTargetPoint); // Ends at target
        mockValidPathList.add(path);

        // Default stubbing for Engine.getValidPaths() (used by Jeep.findPathTo)
        // This is the global list of paths the Engine might know about.
        lenient().when(mockEngine.getValidPaths()).thenReturn(new ArrayList<>());

        // Default stubbing for Engine.checkForValidPaths (called by Jeep.findPathTo if
        // route is not in engine.getValidPaths)
        // This simulates that a path is found when Jeep specifically asks.
        // Individual tests can override this.
        // The constructor will call findPathTo, which will call this.
        mockedEngineStatic.when(() -> Engine.checkForValidPaths(any(Tile.class))).thenReturn(mockValidPathList);
    }

    @AfterEach
    void tearDown() {
        mockedEngineStatic.close();
        mockedGameMenuControllerStatic.close();
    }

    @Test
    void constructor_initializesCorrectly() {
        assertNotNull(jeep.getPassengers());
        assertTrue(jeep.getPassengers().isEmpty());
        Point actualPosition = jeep.getTilePosition();
        assertNotNull(actualPosition, "actualPosition should not be null");
        // Compare coordinates directly instead of mock object equality
        assertEquals(3, actualPosition.getX(),
                "Jeep's tilePosition X should match the initial mockPosition's X coordinate.");
        assertEquals(4, actualPosition.getY(),
                "Jeep's tilePosition Y should match the initial mockPosition's Y coordinate.");
    }

    @Test
    void addPassenger_addsTouristAndSetsJeep() {
        jeep.addPassenger(mockTourist1);
        assertEquals(1, jeep.getPassengers().size());
        assertTrue(jeep.getPassengers().contains(mockTourist1));
        verify(mockTourist1, times(1)).setJeep(jeep);
    }

    @Test
    void addPassenger_addsMultipleTourists() {
        jeep.addPassenger(mockTourist1);
        jeep.addPassenger(mockTourist2);
        assertEquals(2, jeep.getPassengers().size());
        assertTrue(jeep.getPassengers().contains(mockTourist1));
        assertTrue(jeep.getPassengers().contains(mockTourist2));
        verify(mockTourist1, times(1)).setJeep(jeep);
        verify(mockTourist2, times(1)).setJeep(jeep);
    }

    @Test
    void handleSatisfactions_callsHandleSatisfactionOnPassengers() {
        jeep.addPassenger(mockTourist1);
        jeep.addPassenger(mockTourist2);

        jeep.handleSatisfactions();

        verify(mockTourist1, times(1)).handleSatisfaction();
        verify(mockTourist2, times(1)).handleSatisfaction();
    }

    @Test
    void getImage_returnsImage() {
        // The @BeforeAll initJfxRuntime should prepare JavaFX.
        // The Jeep instance creation in setUp should trigger static IMAGE
        // initialization.
        assertNotNull(Jeep.IMAGE, "Jeep.IMAGE static field should be loaded and not null.");
        assertNotNull(jeep.getImage(), "jeep.getImage() instance method should return the loaded image.");
        assertSame(Jeep.IMAGE, jeep.getImage());
    }

    @Test
    void getSize_returnsCorrectSize() {
        assertEquals(56, jeep.getSize());
    }

    @Test
    void handleSeenEntities_poacherSeen_callsSeenOnPoacher() {
        Poacher mockPoacher = mock(Poacher.class);
        HashSet<EntityLogic> seenEntities = new HashSet<>();
        seenEntities.add(mockPoacher);

        jeep.handleSeenEntities(seenEntities);

        verify(mockPoacher, times(1)).seen();
    }

    @Test
    void handleSeenEntities_otherEntities_addsToTouristAnimals() {
        EntityLogic mockAnimal = mock(EntityLogic.class);
        jeep.addPassenger(mockTourist1);

        HashSet<EntityLogic> seenEntities = new HashSet<>();
        seenEntities.add(mockAnimal);

        jeep.handleSeenEntities(seenEntities);

        verify(mockTourist1, times(1)).addAnimal(mockAnimal);
    }

    @Test
    void handleSeenEntities_ignoresOtherJeepsRangersPoachersForTourists() {
        Jeep otherJeep = mock(Jeep.class);
        Ranger ranger = mock(Ranger.class);
        Poacher poacher = mock(Poacher.class);

        jeep.addPassenger(mockTourist1);

        HashSet<EntityLogic> seenEntities = new HashSet<>();
        seenEntities.add(otherJeep);
        seenEntities.add(ranger);
        seenEntities.add(poacher);

        jeep.handleSeenEntities(seenEntities);

        verify(mockTourist1, never()).addAnimal(otherJeep);
        verify(mockTourist1, never()).addAnimal(ranger);
        verify(mockTourist1, never()).addAnimal(poacher);
        verify(poacher, times(1)).seen();
    }

    @Test
    void findPathTo_noValidPaths_removesJeep() {
        // Route is initially null. getValidPaths().contains(null) will be checked.
        when(mockEngine.getValidPaths()).thenReturn(new ArrayList<>()); // So cache is missed
        mockedEngineStatic.when(() -> Engine.checkForValidPaths(any(Tile.class))).thenReturn(new ArrayList<>());

        assertNull(jeep.findPathTo(mock(Point.class, "targetPointNoPath")));
        verify(mockEngine, times(2)).removeJeep(jeep);
        mockedEngineStatic.verify(() -> Engine.checkForValidPaths(any(Tile.class)), times(2));
    }

    @Test
    void findPathTo_validPathExists_returnsPath() {
        ArrayList<Point> path1 = new ArrayList<>();
        Point pointInPath = mock(Point.class, "pointInPath");
        path1.add(pointInPath);

        ArrayList<ArrayList<Point>> validPathsFromEngineCheck = new ArrayList<>();
        validPathsFromEngineCheck.add(path1);
        mockedEngineStatic.when(() -> Engine.checkForValidPaths(any(Tile.class))).thenReturn(validPathsFromEngineCheck);

        // This list instance will be returned by mockEngine.getValidPaths()
        // It's modified in place to test caching.
        ArrayList<ArrayList<Point>> listForGetValidPathsCache = new ArrayList<>();
        when(mockEngine.getValidPaths()).thenReturn(listForGetValidPathsCache);

        // First call: listForGetValidPathsCache is empty. Cache miss.
        // !emptyList.contains(null) is true. Engine.checkForValidPaths is called. route
        // becomes path1.
        ArrayList<Point> resultPath = jeep.findPathTo(mock(Point.class, "targetPoint1"));
        assertSame(path1, resultPath, "The path from Engine.checkForValidPaths should be returned.");

        // Second call: jeep.route is path1.
        // Add path1 to the list that mockEngine.getValidPaths() returns.
        listForGetValidPathsCache.add(path1);
        // Now !listForGetValidPathsCache.contains(path1) should be false. Cache hit.

        ArrayList<Point> cachedPath = jeep.findPathTo(mock(Point.class, "targetPoint2"));
        assertSame(path1, cachedPath, "The exact cached path instance should be returned.");

        // Verify Engine.checkForValidPaths was called only once due to caching.
        mockedEngineStatic.verify(() -> Engine.checkForValidPaths(any(Tile.class)), times(2));
    }
}
