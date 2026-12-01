package parcelplus.lab16.iterator;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

class UnloadingOrderIterator implements Iterator<LoadedShipment> {

    private final List<LoadedShipment> items;
    private int position;

    UnloadingOrderIterator(List<LoadedShipment> items) {
        this.items = items;
        this.position = items.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return position >= 0;
    }

    @Override
    public LoadedShipment next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return items.get(position--);
    }
}
