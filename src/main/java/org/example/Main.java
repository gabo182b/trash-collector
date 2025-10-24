package org.example;

public class Main {
    public static void main(String[] args) {
        House h1 = new House("A", 200 );
        House h2 = new House("B", 150 );
        House h3 = new House("C", 1000 );

        h1.showHouseInfo();
        h2.showHouseInfo();
        h3.showHouseInfo();

        Truck t1 = new Truck("A-1");
        Truck t2 = new Truck("B-8");

        t1.showTruckInfo();
        t2.showTruckInfo();

//        Truck 1
        t1.loadGarbage(h1, 200);
        h1.showHouseInfo();
        t1.showTruckInfo();

        t1.loadGarbage(h2, 75);
        h2.showHouseInfo();
        t1.showTruckInfo();

        t1.unloadGarbage();

//        Truck 2
        t2.loadGarbage(h2,75);
        h2.showHouseInfo();
        t2.showTruckInfo();

        t2.loadGarbage(h3, 1000);
        h2.showHouseInfo();
        t2.showTruckInfo();

        t2.unloadGarbage();

//        Result
        t1.showTruckInfo();
        t2.showTruckInfo();

        Truck.printTotalGarbageLoad();

    }
}