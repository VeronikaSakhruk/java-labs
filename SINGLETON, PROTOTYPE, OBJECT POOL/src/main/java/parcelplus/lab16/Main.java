package parcelplus.lab16;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import parcelplus.Log;
import parcelplus.lab16.iterator.Bag;
import parcelplus.lab16.iterator.LoadedShipment;
import parcelplus.lab16.iterator.Pallet;
import parcelplus.lab16.iterator.Truck;
import parcelplus.lab16.memento.Sorter;
import parcelplus.lab16.memento.SorterBackups;
import parcelplus.lab16.visitor.CarbonFootprintVisitor;
import parcelplus.lab16.visitor.CustomsInfoVisitor;
import parcelplus.lab16.visitor.DeliveryCostVisitor;
import parcelplus.lab16.visitor.Freight;
import parcelplus.lab16.visitor.InternationalShipment;
import parcelplus.lab16.visitor.Letter;
import parcelplus.lab16.visitor.Parcel;
import parcelplus.lab16.visitor.Shipment;
import parcelplus.lab16.visitor.ShipmentVisitor;

public class Main {

    public static void main(String[] args) {
        Log.log("Main", "=== Task 1: Sorter state recovery (Memento) ===");
        demonstrateSorterRecovery();
        Log.log("Main", "=== Task 2: Shipments in a truck (Iterator) ===");
        demonstrateTruckTraversal();
        Log.log("Main", "=== Task 3: Operations on shipments (Visitor) ===");
        demonstrateOperations();
    }

    private static void demonstrateSorterRecovery() {
        Sorter sorter = new Sorter();
        SorterBackups backups = new SorterBackups();
        sorter.configure("Khotyn", "Kelmentsi", "Hlyboka");
        sorter.enqueue("PS-1", "Khotyn");
        sorter.enqueue("PS-2", "Kelmentsi");
        sorter.enqueue("PS-3", "Khotyn");
        sorter.enqueue("PS-4", "Hlyboka");
        sorter.enqueue("PS-5", "Khotyn");
        sorter.enqueue("PS-6", "Kelmentsi");

        for (int i = 0; i < 3; i++) {
            sorter.processNext();
        }
        Log.log("Main", "Before saving: " + sorter.describe());
        backups.save(sorter);

        sorter.processNext();
        sorter.processNext();
        Log.log("Main", "Before saving: " + sorter.describe());
        backups.save(sorter);

        sorter.enqueue("PS-7", "Hlyboka");
        sorter.enqueue("PS-8", "Khotyn");
        sorter.processNext();
        sorter.processNext();
        Log.log("Main", "Before the failure: " + sorter.describe());
        sorter.crash();

        backups.restoreLatest(sorter);
        Log.log("Main", "After restoring the latest snapshot: " + sorter.describe());
        backups.restore(sorter, 1);
        Log.log("Main", "After restoring the previous snapshot: " + sorter.describe());
    }

    private static void demonstrateTruckTraversal() {
        Truck truck = new Truck("T-5");
        truck.add(new Pallet("P-1")
                .add(new Bag("B-1")
                        .add(new LoadedShipment("PS-101", 4, 0))
                        .add(new LoadedShipment("PS-102", 2, 1500))
                        .add(new Bag("B-2")
                                .add(new LoadedShipment("PS-103", 6, 0))
                                .add(new LoadedShipment("PS-104", 1, 800)))));
        truck.add(new Pallet("P-2")
                .add(new Bag("B-3")
                        .add(new LoadedShipment("PS-105", 3, 0))
                        .add(new Bag("B-4")
                                .add(new LoadedShipment("PS-107", 5, 2500))
                                .add(new Bag("B-5")
                                        .add(new LoadedShipment("PS-108", 7, 0)))))
                .add(new Bag("B-6")
                        .add(new LoadedShipment("PS-106", 8, 300))));
        truck.add(new Pallet("P-3")
                .add(new Bag("B-7")
                        .add(new LoadedShipment("PS-109", 9, 0))
                        .add(new LoadedShipment("PS-110", 10, 4000))));

        for (String line : truck.describe().split("\n")) {
            Log.log("Main", line);
        }
        Log.log("Main", "Route order: " + ids(truck.routeOrder()));
        Log.log("Main", "Unloading order: " + ids(truck.unloadingOrder()));
        Log.log("Main", "Declared value only: " + ids(truck.declaredValueOnly()));

        Iterator<LoadedShipment> route = truck.routeOrder();
        Iterator<LoadedShipment> unloading = truck.unloadingOrder();
        for (int i = 0; i < 3; i++) {
            Log.log("Main", "Two traversals at once: route -> " + route.next().id()
                    + ", unloading -> " + unloading.next().id());
        }
    }

    private static String ids(Iterator<LoadedShipment> iterator) {
        List<String> ids = new ArrayList<>();
        while (iterator.hasNext()) {
            ids.add(iterator.next().id());
        }
        return String.join(", ", ids);
    }

    private static void demonstrateOperations() {
        List<Shipment> shipments = List.of(
                new Letter("L-1", 0.05),
                new Parcel("P-1", 2.5, 1200),
                new Parcel("P-2", 0.8, 0),
                new Freight("F-1", 120, 1.8),
                new InternationalShipment("I-1", 3.2, "Poland", 2000));

        DeliveryCostVisitor cost = new DeliveryCostVisitor();
        Log.log("Main", "Delivery cost, total before: " + Log.fmt(cost.total()) + " UAH");
        applyToAll(shipments, cost);
        Log.log("Main", "Delivery cost, total after: " + Log.fmt(cost.total()) + " UAH");

        CustomsInfoVisitor customs = new CustomsInfoVisitor();
        Log.log("Main", "Customs declarations before: " + customs.declarations());
        applyToAll(shipments, customs);
        Log.log("Main", "Customs declarations after: " + customs.declarations());

        Log.log("Main", "Carbon footprint operation added with one new class");
        CarbonFootprintVisitor carbon = new CarbonFootprintVisitor();
        Log.log("Main", "Carbon footprint, total before: " + Log.fmt(carbon.total()) + " kg CO2");
        applyToAll(shipments, carbon);
        Log.log("Main", "Carbon footprint, total after: " + Log.fmt(carbon.total()) + " kg CO2");
    }

    private static void applyToAll(List<Shipment> shipments, ShipmentVisitor visitor) {
        for (Shipment shipment : shipments) {
            shipment.accept(visitor);
        }
    }
}
