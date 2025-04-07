package me.pixelbetyarok.core;

import me.pixelbetyarok.interfaces.Serializable;
import me.pixelbetyarok.world.Map;

public class Engine implements Serializable { // TODO: rename?

    // region fields
    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;
    public static final int MAP_WIDTH = 32;
    public static final int MAP_HEIGHT = 18;
    public static final int MINIMAP_WIDTH = 356;
    public static final int MINIMAP_HEIGHT = 202;
    // region fields
    private String gameName;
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
    private long seed;

    //For further Money update, use:
        /*
        Engine.getInstance().getMoney().changeMoney(100);
        GameMenuController.instance.updateMoneyDisplay();
         */

    // endregion

    // Constructor
    private Engine(long seed) {
        this.seed = seed;
        map = MapGenerator.generateMap(seed, MAP_WIDTH, MAP_HEIGHT);
        this.DIFFICULTY = null;
        money = new Money(9876);
        // TODO: implement constructor
    }

    private static Engine instance;
    public static void createInstance(String gameName, long seed) {
        instance = new Engine(seed);
        instance.gameName = gameName;
    }
    public static Engine getInstance() {
        if(instance == null)
            throw new IllegalStateException("Engine has not been created");
        return instance;
    }
    public static void setInstance(Engine instance) {
        Engine.instance = instance;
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


    public String getGameName() {
        return gameName;
    }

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

    public long getSeed() {
        return seed;
    }
    // endregion
}
