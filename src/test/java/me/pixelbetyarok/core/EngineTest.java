package me.pixelbetyarok.core;

import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.entities.Poacher; // Added import
import me.pixelbetyarok.entities.Ranger; // Added import
import me.pixelbetyarok.entities.animal.Elephant;
import me.pixelbetyarok.entities.animal.Lion;
import me.pixelbetyarok.entities.animal.Zebra; // Assuming Zebra class exists for animalTypeCount
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point; // Import for Point
import me.pixelbetyarok.world.Terrain;
import me.pixelbetyarok.world.Tile;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field; // Added for reflection
import java.util.ArrayList;
import java.util.Calendar; // Added for GregorianCalendar
import java.util.GregorianCalendar;
import java.util.HashMap; // Added for casting HashMaps from reflection
import java.util.LinkedList; // Added for casting LinkedList from reflection

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.layout.Pane;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(OrderAnnotation.class)
class EngineTest {

    private Engine engine;
    private MockedStatic<GameMenuController> mockedGameMenuController;
    private MockedStatic<MapGenerator> mockedMapGenerator;

    @Mock
    private GameMenuController gameMenuControllerMock;
    @Mock
    private Map mapMock;
    // Tile mock was present but not consistently used for all tile interactions.
    // For simplicity, direct Tile instantiation is used in tests where specific
    // tile state is needed.
    // @Mock
    // private Tile tileMock;
    @Mock
    private Money moneyMock; // This mock is not directly injected into Engine, so its usage is limited.

    @Test
    @Order(1)
    void testGetInstance() {
        assertThrows(IllegalStateException.class, () -> {
            Engine.getInstance();
        }, "getInstance should throw IllegalStateException if instance is not initialized.");
    }

    @Nested
    @Order(2)
    private class EngineAfterInitTest {

        @BeforeEach
        void setUp() {
            // Mock GameMenuController static getInstance() method
            // This is crucial because Engine heavily relies on it.
            mockedGameMenuController = Mockito.mockStatic(GameMenuController.class);
            mockedGameMenuController.when(GameMenuController::getInstance).thenReturn(gameMenuControllerMock);

            // Mock getEntityPane() and getChildren() to avoid NullPointerExceptions
            Pane specificMockPane = mock(Pane.class);
            @SuppressWarnings("unchecked")
            ObservableList<Node> mockChildren = mock(ObservableList.class);
            // Make stubs lenient as they might not be used in all tests
            Mockito.lenient().when(specificMockPane.getChildren()).thenReturn(mockChildren);
            Mockito.lenient().when(gameMenuControllerMock.getEntityPane()).thenReturn(specificMockPane);

            // Mock MapGenerator for controlled map creation
            mockedMapGenerator = Mockito.mockStatic(MapGenerator.class);
            // This stub is likely used by all tests via Engine.createInstance(), so strict
            // is okay.
            when(MapGenerator.generateMap(anyLong(), anyInt(), anyInt())).thenReturn(mapMock);
            // Ensure Tile constructor calls in mocks match the actual constructor
            // Make stubs on mapMock lenient
            Mockito.lenient().when(mapMock.getEntrance()).thenReturn(new Tile(0, 0, 0.0, Terrain.PLAIN, Nature.ROAD));
            Mockito.lenient().when(mapMock.getExit()).thenReturn(new Tile(1, 0, 0.0, Terrain.PLAIN, Nature.ROAD));
            ArrayList<ArrayList<Tile>> tiles = new ArrayList<>();
            ArrayList<Tile> row = new ArrayList<>();
            row.add(new Tile(0, 0, 0.0, Terrain.PLAIN, Nature.ROAD));
            row.add(new Tile(1, 0, 0.0, Terrain.PLAIN, Nature.ROAD));
            tiles.add(row);
            Mockito.lenient().when(mapMock.getTiles()).thenReturn(tiles);

            // Ensure this line is uncommented and corrected, and make it lenient
            Mockito.lenient().when(mapMock.getTile(Mockito.any(Point.class)))
                    .thenReturn(new Tile(0, 0, 0.0, Terrain.PLAIN, Nature.EMPTY));

            // Create a new Engine instance for each test
            // The seed value 123L is arbitrary.
            Engine.createInstance("TestGame", Difficulty.EASY, 123L);
            engine = Engine.getInstance();

            // Replace the default Money object with a mock for better control in tests
            // This requires a setter or a way to inject the mock.
            // For now, we'll assume Engine.money can be accessed or we test its effects
            // indirectly.
            // If direct replacement is not possible, tests for money will be more complex.
            // Let's try to mock the money object used by the engine instance.
            // This is a bit of a hack, ideally Money would be injectable.
            // We can't directly replace engine.money if it's private and has no setter.
            // So, we'll test money interactions by observing outcomes.
        }

        @AfterEach
        void tearDown() {
            // Release static mocks
            mockedGameMenuController.close();
            mockedMapGenerator.close();
            // Reset the singleton instance to ensure test isolation
            Engine.setDeserializedInstance(null); // Or a dedicated reset method if available
        }

        @Test
        void testSingletonInstance() {
            assertNotNull(engine, "Engine instance should not be null after createInstance.");
            Engine sameInstance = Engine.getInstance();
            assertSame(engine, sameInstance, "getInstance should return the same instance.");
        }

        @Test
        void testInitialState() {
            assertEquals("TestGame", engine.getGameName());
            assertEquals(Difficulty.EASY, engine.getDifficulty());
            assertEquals(123L, engine.getSeed());
            assertNotNull(engine.getMoney());
            assertTrue(engine.getMoney().getMoney() > 0, "Initial money should be positive for EASY difficulty.");
            assertEquals(GameSpeed.HOUR, engine.getGameSpeed());
            assertEquals(0.5, (double) getPrivateField(engine, "satisfaction"), 0.01);
            assertEquals(50, (int) getPrivateField(engine, "entranceFee"));
            assertNotNull(engine.getMap());
            assertTrue(engine.getRangers().isEmpty());
            assertTrue(engine.getPoachers().isEmpty());
            assertTrue(((ArrayList<?>) getPrivateField(engine, "jeeps")).isEmpty());
            assertTrue(((LinkedList<?>) getPrivateField(engine, "tourists")).isEmpty());
            assertTrue(((ArrayList<?>) getPrivateField(engine, "groups")).isEmpty());
        }

        @Test
        void testBuyLand_SufficientFunds_ChangesNature() {
            Tile testTile = new Tile(5, 5, 0.0, Terrain.PLAIN, Nature.EMPTY);
            // If mapMock.getTile is used by Engine.buyLand, it needs to be mocked.
            // Assuming buyLand directly modifies the passed Tile object for this test.
            // when(mapMock.getTile(new Point(5,5))).thenReturn(testTile);
            engine.getMoney().setMoney(10000); // Assuming Money has a setter for testing

            engine.buyLand(testTile, Nature.GRASS);

            assertEquals(Nature.GRASS, testTile.getNature());
            assertEquals(10000 - 300, engine.getMoney().getMoney());
            // Note: The original verify for updateTime might be incorrect as buyLand
            // doesn't directly call it.
            // It calls updateMoneyDisplay and potentially updateSatisfaction.
            // Corrected verification to times(2) as setMoney and changeMoney both call it.
            verify(gameMenuControllerMock, times(2)).updateMoneyDisplay();
        }

        @Test
        void testBuyLand_InsufficientFunds_NoChange() {
            Tile testTile = new Tile(5, 5, 0.0, Terrain.PLAIN, Nature.EMPTY);
            // when(mapMock.getTile(new Point(5,5))).thenReturn(testTile);
            engine.getMoney().setMoney(100); // Insufficient funds for GRASS (300)

            engine.buyLand(testTile, Nature.GRASS);

            assertEquals(Nature.EMPTY, testTile.getNature());
            assertEquals(100, engine.getMoney().getMoney());
        }

        @Test
        void testBuyLand_Road_UpdatesPaths() {
            // Tile to be purchased
            Tile testTile = new Tile(0, 1, 0.0, Terrain.PLAIN, Nature.EMPTY); // Next to entrance (0,0)
            engine.getMoney().setMoney(1000);

            // Define entrance and exit for this specific test
            Tile entranceTile = new Tile(0, 0, 0.0, Terrain.PLAIN, Nature.ROAD);
            Tile exitTile = new Tile(0, 2, 0.0, Terrain.PLAIN, Nature.ROAD); // Exit further away

            // Re-stub getEntrance() and getExit() for this test case
            // Make them lenient as they might be called multiple times or not at all by
            // other parts of Engine logic
            Mockito.lenient().when(mapMock.getEntrance()).thenReturn(entranceTile);
            Mockito.lenient().when(mapMock.getExit()).thenReturn(exitTile);

            // Adjust the mocked map tiles to reflect a scenario where testTile can connect
            // entrance and exit
            ArrayList<ArrayList<Tile>> currentTiles = new ArrayList<>();
            ArrayList<Tile> r0 = new ArrayList<>();
            r0.add(entranceTile); // Tile at (0,0)
            currentTiles.add(r0);

            ArrayList<Tile> r1 = new ArrayList<>();
            r1.add(testTile); // Tile at (0,1) - this is the one we buy
            currentTiles.add(r1);

            ArrayList<Tile> r2 = new ArrayList<>();
            r2.add(exitTile); // Tile at (0,2)
            currentTiles.add(r2);

            Mockito.lenient().when(mapMock.getTiles()).thenReturn(currentTiles);

            engine.buyLand(testTile, Nature.ROAD); // Buy the intermediate tile as road

            assertEquals(Nature.ROAD, testTile.getNature());
            assertTrue((boolean) getPrivateField(engine, "hasValidPaths"),
                    "Should have valid paths after creating a connecting road.");
        }

        @Test
        void testSetSpeed() {
            engine.setSpeed(GameSpeed.DAY);
            assertEquals(GameSpeed.DAY, engine.getGameSpeed());
            engine.setSpeed(GameSpeed.PAUSE);
            assertEquals(GameSpeed.PAUSE, engine.getGameSpeed());
        }

        @Test
        void testBuyJeep_SufficientFunds() {
            engine.getMoney().setMoney(1000);
            int initialJeepAmount = getPrivateField(engine, "jeepAmount");
            engine.buyJeep();
            assertEquals(1000 - 250, engine.getMoney().getMoney());
            assertEquals(initialJeepAmount + 1, (int) getPrivateField(engine, "jeepAmount"));
        }

        @Test
        void testBuyJeep_InsufficientFunds() {
            engine.getMoney().setMoney(100);
            int initialJeepAmount = getPrivateField(engine, "jeepAmount");
            engine.buyJeep();
            assertEquals(100, engine.getMoney().getMoney());
            assertEquals(initialJeepAmount, (int) getPrivateField(engine, "jeepAmount"));
        }

        @Test
        void testBuyJeep_MaxAmountReached() {
            engine.getMoney().setMoney(50000);
            for (int i = 0; i < 15; i++) {
                engine.buyJeep();
            }
            int currentJeepAmount = getPrivateField(engine, "jeepAmount");
            assertEquals(15, currentJeepAmount);
            long moneyBeforeLastAttempt = engine.getMoney().getMoney();
            engine.buyJeep(); // Try to buy 16th
            assertEquals(15, (int) getPrivateField(engine, "jeepAmount"));
            assertEquals(moneyBeforeLastAttempt, engine.getMoney().getMoney());
        }

        @Test
        void testSpawnEntity_Lion() {
            engine.getMoney().setMoney(1000);
            ArrayList<?> initialGroups = getPrivateField(engine, "groups");
            int initialGroupCount = initialGroups.size();
            EntityLogic lion = engine.spawn("lion", 1, 1);
            assertNotNull(lion);
            assertTrue(lion instanceof Lion);
            assertEquals(initialGroupCount + 1, ((ArrayList<?>) getPrivateField(engine, "groups")).size()); // Lion
                                                                                                            // creates
                                                                                                            // a new
                                                                                                            // group
            // Money is not deducted by spawn directly, but by buyEntity
            verify(gameMenuControllerMock.getEntityPane().getChildren(), times(1)).add(lion.getView());
        }

        @Test
        void testSpawnEntity_InvalidName() {
            assertThrows(IllegalArgumentException.class, () -> {
                engine.spawn("dragon", 1, 1);
            });
        }

        @Test
        void testBuyEntity_SufficientFunds_Lion() {
            engine.getMoney().setMoney(1000);
            Tile targetTile = new Tile(2, 2, 0.0, Terrain.PLAIN, Nature.GRASS);
            ArrayList<?> initialGroups = getPrivateField(engine, "groups");
            int initialGroupCount = initialGroups.size();

            engine.buyEntity(targetTile, CursorOption.LION);

            assertEquals(1000 - 150, engine.getMoney().getMoney());
            assertEquals(initialGroupCount + 1, ((ArrayList<?>) getPrivateField(engine, "groups")).size());
            // Verify spawn was called indirectly
            verify(gameMenuControllerMock.getEntityPane().getChildren(), times(1)).add(any(javafx.scene.Node.class));
        }

        @Test
        void testBuyEntity_InsufficientFunds_Lion() {
            engine.getMoney().setMoney(100); // Lion costs 150
            Tile targetTile = new Tile(2, 2, 0.0, Terrain.PLAIN, Nature.GRASS);
            ArrayList<?> initialGroups = getPrivateField(engine, "groups");
            int initialGroupCount = initialGroups.size();
            long moneyBefore = engine.getMoney().getMoney();

            engine.buyEntity(targetTile, CursorOption.LION);

            assertEquals(moneyBefore, engine.getMoney().getMoney());
            assertEquals(initialGroupCount, ((ArrayList<?>) getPrivateField(engine, "groups")).size());
            verify(gameMenuControllerMock.getEntityPane().getChildren(), never()).add(any(javafx.scene.Node.class));
        }

        @Test
        void testOnUpdate_TimeProgression() {
            double initialTime = engine.getTime();
            engine.setSpeed(GameSpeed.HOUR); // 1x speed
            engine.onUpdate(1.0); // Simulate 1 second of real time
            assertEquals(initialTime + 1.0, engine.getTime(), 0.001);
            verify(gameMenuControllerMock, times(1)).updateTime(any(GregorianCalendar.class));
        }

        @Test
        void testOnUpdate_Paused_NoTimeProgression() {
            double initialTime = engine.getTime();
            engine.setSpeed(GameSpeed.PAUSE);
            engine.onUpdate(1.0);
            assertEquals(initialTime, engine.getTime(), 0.001);
            // updateTime should not be called if paused and no other side effects trigger
            // it
            // However, the current Engine.onUpdate calls it even if paused, then returns.
            // This might be a slight inefficiency in Engine or a design choice.
            // For this test, we'll assert based on current behavior.
            verify(gameMenuControllerMock, never()).updateTime(any(GregorianCalendar.class));
        }

        @Test
        void testGameOverCondition_Lose_NoMoneyNoAnimals() {
            engine.getMoney().setMoney(0);
            setPrivateField(engine, "herbivoresChanged", true);
            setPrivateField(engine, "carnivoresChanged", true);
            setPrivateField(engine, "moneychanged", true);
            setPrivateField(engine, "herbivores", 0);
            setPrivateField(engine, "carnivores", 0);

            assertEquals(GameResult.LOSE, engine.gameOverCondition(Difficulty.EASY));
        }

        @Test
        void testGameOverCondition_Win_EnoughWinningMonths() {
            HashMap<Difficulty, Integer> difficultyWinTimes = getStaticPrivateField(Engine.class, "difficultyWinTimes");
            setPrivateField(engine, "winningMonths", difficultyWinTimes.get(Difficulty.EASY));
            assertEquals(GameResult.WIN, engine.gameOverCondition(Difficulty.EASY));
        }

        @Test
        void testGameOverCondition_InProgress() {
            engine.getMoney().setMoney(1000);
            setPrivateField(engine, "herbivores", 10); // Assuming herbivores field exists
            setPrivateField(engine, "carnivores", 5);
            setPrivateField(engine, "winningMonths", 0);
            assertNull(engine.gameOverCondition(Difficulty.EASY)); // Should be null if game is ongoing
        }

        @Test
        void testWinningMonthCounter_ConditionsMet_IncrementsWinningMonths() {
            HashMap<String, Integer> winConditions = getStaticPrivateField(Engine.class, "winConditions");
            engine.getMoney().setMoney(winConditions.get("money") + 1000);
            setPrivateField(engine, "visitors", winConditions.get("visitors") + 10);

            GregorianCalendar oldCal = new GregorianCalendar(2023, Calendar.JANUARY, 1);
            GregorianCalendar newCal = new GregorianCalendar(2023, Calendar.JANUARY, 2);

            engine.winningMonthCounter(
                    winConditions.get("herbivores") + 5,
                    winConditions.get("carnivores") + 5,
                    oldCal,
                    newCal);
            assertEquals(1, (int) getPrivateField(engine, "winningMonths"));
        }

        @Test
        void testWinningMonthCounter_ConditionsNotMet_ResetsWinningMonths() {
            HashMap<String, Integer> winConditions = getStaticPrivateField(Engine.class, "winConditions");
            engine.getMoney().setMoney(winConditions.get("money") + 1000);
            setPrivateField(engine, "visitors", winConditions.get("visitors") + 10);
            setPrivateField(engine, "winningMonths", 2); // Pre-set some winning months

            GregorianCalendar oldCal = new GregorianCalendar(2023, Calendar.JANUARY, 1);
            GregorianCalendar newCal = new GregorianCalendar(2023, Calendar.JANUARY, 2);

            engine.winningMonthCounter(
                    winConditions.get("herbivores") - 5, // Too few herbivores
                    winConditions.get("carnivores") + 5,
                    oldCal,
                    newCal);
            assertEquals(0, (int) getPrivateField(engine, "winningMonths"));
        }

        @Test
        void testAnimalTypeCount() {
            // Spawn some animals
            engine.spawn("lion", 1, 1); // Creates a group with one lion
            engine.spawn("lion", 1, 2); // Creates another group with one lion
            engine.spawn("elephant", 2, 1);

            assertEquals(2, engine.animalTypeCount(Lion.class));
            assertEquals(1, engine.animalTypeCount(Elephant.class));
            assertEquals(0, engine.animalTypeCount(Zebra.class)); // Assuming Zebra class exists
        }

        @Test
        void testAddRemovePoacher() {
            Poacher poacher = new Poacher(new me.pixelbetyarok.world.Point(0, 0));
            assertTrue(engine.getPoachers().isEmpty());
            engine.addPoacher(poacher);
            assertEquals(1, engine.getPoachers().size());
            assertTrue(engine.getPoachers().contains(poacher));
            engine.removePoacher(poacher);
            assertTrue(engine.getPoachers().isEmpty());
        }

        @Test
        void testAddRemoveRanger() {
            Ranger ranger = new Ranger(new me.pixelbetyarok.world.Point(0, 0));
            // Mock view creation for Ranger, getView() returns StackPane

            assertTrue(engine.getRangers().isEmpty());
            engine.addRanger(ranger); // addRanger doesn't add to entity pane directly, spawn does
            assertEquals(1, engine.getRangers().size());
            assertTrue(engine.getRangers().contains(ranger));

            engine.removeRanger(ranger); // removeRanger doesn't remove from entity pane, despawn does
            assertTrue(engine.getRangers().isEmpty());
        }

        @Test
        void testSetEntranceFee() {
            engine.setEntranceFee(100);
            assertEquals(100, (int) getPrivateField(engine, "entranceFee"));
        }

        @Test
        void testAddToSatisfaction() {
            // Initial satisfaction is 0.5 (50 * 50 / 100.0 / 50.0)
            // lastFifty is initialized with 50s
            engine.addToSatisfaction(100); // Add one score of 100
            // One 50 is replaced by 100. Sum = 49*50 + 100 = 2450 + 100 = 2550
            // Avg = 2550 / 50.0 = 51.0. Satisfaction = 51.0 / 100.0 = 0.51
            assertEquals(0.51, (double) getPrivateField(engine, "satisfaction"), 0.0001);
            verify(gameMenuControllerMock, times(1)).updateSatisfaction(0.51);

            for (int i = 0; i < 50; i++) { // Fill with 0s
                engine.addToSatisfaction(0);
            }
            assertEquals(0.0, (double) getPrivateField(engine, "satisfaction"), 0.0001);
            verify(gameMenuControllerMock, times(1 + 50)).updateSatisfaction(anyDouble()); // 1 initial + 50 in loop
        }

        // Helper methods for reflection
        @SuppressWarnings("unchecked")
        private <T> T getPrivateField(Object object, String fieldName) {
            try {
                Field field = object.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                return (T) field.get(object);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException("Failed to get private field: " + fieldName, e);
            }
        }

        @SuppressWarnings("unchecked")
        private static <T> T getStaticPrivateField(Class<?> clazz, String fieldName) {
            try {
                Field field = clazz.getDeclaredField(fieldName);
                field.setAccessible(true);
                return (T) field.get(null);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException("Failed to get static private field: " + fieldName, e);
            }
        }

        private void setPrivateField(Object object, String fieldName, Object value) {
            try {
                Field field = object.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                field.set(object, value);
            } catch (NoSuchFieldException | IllegalAccessException e) {
                throw new RuntimeException("Failed to set private field: " + fieldName, e);
            }
        }

    }

}
