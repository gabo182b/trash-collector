package org.example;

public class House {
    private String name;
    private int garbageAmount;

    public House (String name, int garbageAmount) {
        this.name = name;
        this.garbageAmount = garbageAmount;
    }

    public void showHouseInfo() {
        System.out.println("House " + this.name + " has " + this.garbageAmount + "kg of garbage");
    }

    public int getHouseGarbage() {
        return this.garbageAmount;
    }

    public void emptyHouseGarbage(int amount) {
        this.garbageAmount -= amount;
    }
}
