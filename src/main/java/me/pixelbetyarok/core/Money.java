package me.pixelbetyarok.core;

import me.pixelbetyarok.ui.GameMenuController;

import java.io.Serializable;

/**
 * Represents the player's monetary resources in the game.
 * This class manages the player's available funds, providing methods to check, change,
 * and validate the money balance. It also updates the UI when the balance changes.
 */
public class Money implements Serializable {

    private int money;

    /**
     * Constructs a new Money object with the specified initial amount.
     *
     * @param money The initial amount of money
     */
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

    /**
     * Changes the current money amount by adding or subtracting the specified value.
     * This method updates the UI to reflect the new balance.
     *
     * @param money The amount to add (positive) or subtract (negative)
     */
    public void changeMoney(int money) {
        this.money += money;
        GameMenuController.getInstance().updateMoneyDisplay();
    }

    /**
     * Checks if the current money amount is greater than or equal to the specified value.
     * This method is useful for validating if the player can afford a purchase.
     *
     * @param money The amount to compare against
     * @return True if the current balance is greater than or equal to the specified amount, false otherwise
     */
    public boolean moreThanOrEqual(int money) {
        return this.money >= money;
    }
}
