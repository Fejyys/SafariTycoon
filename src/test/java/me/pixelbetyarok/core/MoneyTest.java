package me.pixelbetyarok.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MoneyTest {

    @Test
    public void testMoneyConstructor() {
        Money money = new Money(1234);
        assertEquals(1234, money.getMoney(), "Constructor didn't properly set the money field");
    }

    @Test
    public void testChangeMoneyPositiveValue() {
        Money money = new Money(500);
        money.changeMoney(200);
        assertEquals(700, money.getMoney(), "changeMoney did not correctly add a positive value");
    }

    @Test
    public void testChangeMoneyNegativeValue() {
        Money money = new Money(500);
        money.changeMoney(-200);
        assertEquals(300, money.getMoney(), "changeMoney did not correctly subtract a negative value");
    }

    @Test
    public void testMoreThanOrEqualTrue() {
        Money money = new Money(1000);
        assertTrue(money.moreThanOrEqual(500), "moreThanOrEqual should return true for a smaller amount");
        assertTrue(money.moreThanOrEqual(1000), "moreThanOrEqual should return true when the amounts are equal");
    }

    @Test
    public void testMoreThanOrEqualFalse() {
        Money money = new Money(1000);
        assertFalse(money.moreThanOrEqual(1500), "moreThanOrEqual should return false for a larger amount");
    }

    @Test
    public void testChangeMoneyToNegativeTotal() {
        Money money = new Money(300);
        money.changeMoney(-500);
        assertEquals(-200, money.getMoney(), "changeMoney should allow the total to go negative");
    }

    @Test
    public void testZeroValues() {
        Money money = new Money(0);
        assertEquals(0, money.getMoney(), "Constructor should properly handle zero values");
        assertTrue(money.moreThanOrEqual(0), "Zero should be considered more than or equal to zero");
        assertFalse(money.moreThanOrEqual(1), "Zero should not be considered more than or equal to one");
    }

    @Test
    public void testLargeValues() {
        Money money = new Money(Integer.MAX_VALUE);
        assertTrue(money.moreThanOrEqual(Integer.MAX_VALUE), "Large values should be handled correctly");
        money.changeMoney(-1);
        assertEquals(Integer.MAX_VALUE - 1, money.getMoney(), "Large subtraction shouldn't cause issues");
    }
}