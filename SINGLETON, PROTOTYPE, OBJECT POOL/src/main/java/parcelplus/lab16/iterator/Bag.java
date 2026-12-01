package parcelplus.lab16.iterator;

import java.util.ArrayList;
import java.util.List;

public class Bag {

    private final String id;
    private final List<LoadedShipment> shipments = new ArrayList<>();
    private final List<Bag> innerBags = new ArrayList<>();

    public Bag(String id) {
        this.id = id;
    }

    public Bag add(LoadedShipment shipment) {
        shipments.add(shipment);
        return this;
    }

    public Bag add(Bag bag) {
        innerBags.add(bag);
        return this;
    }

    void collect(List<LoadedShipment> result) {
        result.addAll(shipments);
        for (Bag bag : innerBags) {
            bag.collect(result);
        }
    }

    String describe(String indent) {
        List<String> ids = new ArrayList<>();
        for (LoadedShipment shipment : shipments) {
            ids.add(shipment.id());
        }
        StringBuilder text = new StringBuilder(indent + "Bag " + id + ": " + String.join(" ", ids));
        for (Bag bag : innerBags) {
            text.append('\n').append(bag.describe(indent + "  "));
        }
        return text.toString();
    }
}
