package me.pixelbetyarok.core;

import me.pixelbetyarok.interfaces.Serializable;
import me.pixelbetyarok.world.Map;

public class Engine implements Serializable { // TODO: rename?

    // region fields
    private int entranceFee; // TODO: implement entrance fee
    private int money;
    private int time;
    private int visitors;
    private int herbivoresCount;
    private int carnivoresCount;
    private Integer timeWin;
    private GameSpeed speed;
    private Map map;
    private final Difficulty DIFFICULTY;
    // endregion

    // Constructor
    public Engine() {
        this.DIFFICULTY = null;
        // TODO: implement constructor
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
    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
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
    // endregion
}
