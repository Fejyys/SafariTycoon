package me.pixelbetyarok.core;

import me.pixelbetyarok.ui.GameMenuController;

import java.io.Serializable;

public class Money implements Serializable {

    private int money;

    // Constructor

    public Money(int money) {
        this.money = money;
    }

    // Getter, *setter* (more like changer)

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) { // Added for testing
        this.money = money;
        GameMenuController.getInstance().updateMoneyDisplay(); // Keep existing behavior
    }

    public void changeMoney(int money) {
        this.money += money;
        GameMenuController.getInstance().updateMoneyDisplay();
    }

    // Functions

    public boolean moreThanOrEqual(int money) {
        return this.money >= money;
    }
}
