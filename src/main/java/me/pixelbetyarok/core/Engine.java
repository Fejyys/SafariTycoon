package me.pixelbetyarok.core;

import javafx.scene.layout.GridPane;
import me.pixelbetyarok.interfaces.Serializable;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Tile;

public class Engine implements Serializable { // TODO: rename?

    // region fields
    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;
    public static final int MAP_WIDTH = 64;
    public static final int MAP_HEIGHT = 64;
    public static final int MINIMAP_WIDTH = 356;
    public static final int MINIMAP_HEIGHT = 202;
    // region fields
    private int entranceFee; // TODO: implement entrance fee
    private int time;
    private int visitors;
    private int herbivoresCount;
    private int carnivoresCount;
    private Integer timeWin;
    private GameSpeed speed;
    private Map map;
    private final Difficulty DIFFICULTY;
    private Money money;

    //For further Money update, use:
        /*
        Engine.getInstance().getMoney().changeMoney(100);
        GameMenuController.instance.updateMoneyDisplay();
         */

    // endregion

    // Constructor
    private Engine(long seed) {
        map = MapGenerator.generateMap(seed, MAP_WIDTH, MAP_HEIGHT);
        this.DIFFICULTY = null;
        money = new Money(9876);
        // TODO: implement constructor
    }

    private static Engine instance;
    public static Engine createInstance(long seed) {
        if(instance == null)
            instance = new Engine(seed);
        return instance;
    }
    public static Engine getInstance() {
        if(instance == null)
            throw new IllegalStateException("Engine has not been created");
        return instance;
    }

    public void buyLand(Tile tile, Nature nature)
    {
        if(tile.getNature() != nature) {
            switch (nature) {
                case Nature.GRASS -> {
                    if (money.moreThanOrEqual(300)) {
                        tile.setNature(Nature.GRASS);
                        money.changeMoney(-300);
                    }
                }
                case Nature.BUSH -> {
                    if (money.moreThanOrEqual(450)) {
                        tile.setNature(Nature.BUSH);
                        money.changeMoney(-450);
                    }
                }
                case Nature.TREE ->
                {
                    if(money.moreThanOrEqual(600))
                    {
                        tile.setNature(Nature.TREE);
                        money.changeMoney(-600);
                    }
                }
                case Nature.ROAD ->
                {
                    if(money.moreThanOrEqual(100))
                    {
                        tile.setNature(Nature.ROAD);
                        money.changeMoney(-100);
                    }
                }
                case Nature.WATER ->
                {
                    if(money.moreThanOrEqual(500))
                    {
                        tile.setNature(Nature.WATER);
                        money.changeMoney(-500);
                    }
                }
                case Nature.EMPTY ->
                {
                    tile.setNature(Nature.EMPTY);
                }

            }
        }
    }

    // region functions
    public int gameOverCondition() {
        return 0;
        // TODO: implement gameover/win condition
    }

    // endregion

    // region Serializable
    public String serialize() {
        return "Engine"; // TODO: implement serialization
    }

    public void deserialize(String data) {
        // TODO: implement deserialization
    }
    // endregion

    // region Getters and Setters

    public Money getMoney() {
        return money;
    }

    // gameover/win screenre ha ki akarjuk irni?
    public int getTime() {
        return time;
    }

    public int getVisitors() {
        return visitors;
    }

    public void addVisitor() {
        this.visitors++;
    }

    public void removeVisitor() {
        this.visitors--;
    }

    public int getHerbivoresCount() {
        return herbivoresCount;
    }

    public void addHerbivore() {
        this.herbivoresCount++;
    }

    public void removeHerbivore() {
        this.herbivoresCount--;
    }

    public int getCarnivoresCount() {
        return carnivoresCount;
    }

    public void addCarnivore() {
        this.carnivoresCount++;
    }

    public void removeCarnivore() {
        this.carnivoresCount--;
    }

    public void setSpeed(GameSpeed speed) {
        this.speed = speed;
    }

    public Map getMap() {
        return map;
    }

    public GameSpeed getGameSpeed() { return speed; }
    // endregion
}
