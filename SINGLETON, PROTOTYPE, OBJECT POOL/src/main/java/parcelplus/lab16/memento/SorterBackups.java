package parcelplus.lab16.memento;

import java.util.ArrayList;
import java.util.List;
import parcelplus.Log;

public class SorterBackups {

    private final List<Sorter.Snapshot> snapshots = new ArrayList<>();

    public synchronized void save(Sorter sorter) {
        snapshots.add(sorter.save());
        Log.log("SorterBackups", "Snapshot #" + snapshots.size() + " saved");
    }

    public synchronized void restoreLatest(Sorter sorter) {
        restore(sorter, snapshots.size());
    }

    public synchronized void restore(Sorter sorter, int number) {
        if (number < 1 || number > snapshots.size()) {
            Log.log("SorterBackups", "Snapshot #" + number + " does not exist");
            return;
        }
        Log.log("SorterBackups", "Restoring snapshot #" + number + " of " + snapshots.size());
        sorter.restore(snapshots.get(number - 1));
    }
}
