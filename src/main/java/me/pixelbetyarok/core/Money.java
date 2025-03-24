package me.pixelbetyarok.core;

public class Money {

    private int money;

    //Constructor

    public Money(int money) {
        this.money = money;
    }

    //Getter, *setter* (more like changer)

    public int getMoney() {
        return money;
    }

    public void changeMoney(int money) {
        this.money += money;
    }

    //Functions

    public boolean moreThanOrEqual(int money) {
        return this.money <= money;
    }
}
