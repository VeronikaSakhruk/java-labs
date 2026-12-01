package parcelplus.lab16.iterator;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

class RouteOrderIterator implements Iterator<LoadedShipment> {

    private final List<LoadedShipment> items;
    private int position;

    RouteOrderIterator(List<LoadedShipment> items) {
        this.items = items;
        this.items.sort(Comparator.comparingInt(LoadedShipment::routeStop));
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public LoadedShipment next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return items.get(position++);
    }
}
