package parcelplus.lab16.iterator;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

class DeclaredValueIterator implements Iterator<LoadedShipment> {

    private final List<LoadedShipment> items;
    private int position;

    DeclaredValueIterator(List<LoadedShipment> items) {
        this.items = items;
        skipWithoutValue();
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
        LoadedShipment current = items.get(position++);
        skipWithoutValue();
        return current;
    }

    private void skipWithoutValue() {
        while (position < items.size() && items.get(position).declaredValue() <= 0) {
            position++;
        }
    }
}
