package org.example;

public class Truck {
    private String name;
    private int garbageLoad;
    private static int totalGarbageLoad;

    public Truck(String name) {
        this.name = name;
        this.garbageLoad = 0;
    }

    public void showTruckInfo() {
        System.out.println("Truck " + this.name + " has " + this.garbageLoad + "kg of garbage");
    }

    public void loadGarbage(House h, int amount) {
        int houseGarbage = h.getHouseGarbage();
        if (amount <= houseGarbage) {
            this.garbageLoad += amount;
            h.emptyHouseGarbage(amount);
            totalGarbageLoad += amount;
        }
    }

    public void unloadGarbage() {
        this.garbageLoad = 0;
    }

    public static void printTotalGarbageLoad() {
        System.out.println("Total garbage load: " + Truck.totalGarbageLoad);
    }

}
