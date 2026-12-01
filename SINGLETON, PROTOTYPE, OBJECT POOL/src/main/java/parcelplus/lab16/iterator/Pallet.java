package parcelplus.lab16.iterator;

import java.util.ArrayList;
import java.util.List;

public class Pallet {

    private final String id;
    private final List<Bag> bags = new ArrayList<>();

    public Pallet(String id) {
        this.id = id;
    }

    public Pallet add(Bag bag) {
        bags.add(bag);
        return this;
    }

    void collect(List<LoadedShipment> result) {
        for (Bag bag : bags) {
            bag.collect(result);
        }
    }

    String describe() {
        StringBuilder text = new StringBuilder("Pallet " + id);
        for (Bag bag : bags) {
            text.append('\n').append(bag.describe("  "));
        }
        return text.toString();
    }
}
