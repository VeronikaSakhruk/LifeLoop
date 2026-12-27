package com.lifesim.model;

public class Player {
    private int age;
    private int happiness;
    private int health;
    private int smarts;
    private int looks;

    public Player() {
        age = 0;
        happiness = randomNum();
        health = randomNum();
        smarts = randomNum();
        looks = randomNum();
    }

    private int randomNum() {
        return (int)(Math.random() * 101);
    }

    public void ageUp() {
        age++;
    }

    public int getAge() {
        return age;
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }

    public void addHappiness(int addedValue) {
        this.happiness = clamp(this.happiness + addedValue);
    }

    public void addHealth(int addedValue) {
        this.health = clamp(this.health + addedValue);
    }

    public void addSmarts(int addedValue) {
        this.smarts = clamp(this.smarts + addedValue);
    }

    public void addLooks(int addedValue) {
        this.looks = clamp(this.looks + addedValue);
    }

    public int getHappiness() {
        return happiness;
    }

    public int getHealth() {
        return health;
    }

    public int getSmarts() {
        return smarts;
    }

    public int getLooks() {
        return looks;
    }

    public String toString() {
        return String.format(
            "Age: %d | Health: %d%% | Happiness: %d%% | Smarts: %d%% | Looks: %d%%",
            age, health, happiness, smarts, looks
        );
    }
}
