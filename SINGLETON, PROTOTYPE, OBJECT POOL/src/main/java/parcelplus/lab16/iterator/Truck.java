package parcelplus.lab16.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Truck {

    private final String id;
    private final List<Pallet> pallets = new ArrayList<>();

    public Truck(String id) {
        this.id = id;
    }

    public Truck add(Pallet pallet) {
        pallets.add(pallet);
        return this;
    }

    public Iterator<LoadedShipment> routeOrder() {
        return new RouteOrderIterator(flatten());
    }

    public Iterator<LoadedShipment> unloadingOrder() {
        return new UnloadingOrderIterator(flatten());
    }

    public Iterator<LoadedShipment> declaredValueOnly() {
        return new DeclaredValueIterator(flatten());
    }

    public String describe() {
        StringBuilder text = new StringBuilder("Truck " + id);
        for (Pallet pallet : pallets) {
            text.append('\n').append(pallet.describe());
        }
        return text.toString();
    }

    private List<LoadedShipment> flatten() {
        List<LoadedShipment> result = new ArrayList<>();
        for (Pallet pallet : pallets) {
            pallet.collect(result);
        }
        return result;
    }
}
