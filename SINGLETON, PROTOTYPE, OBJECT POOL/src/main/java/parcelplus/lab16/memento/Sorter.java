package parcelplus.lab16.memento;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import parcelplus.Log;

public class Sorter {

    private record Item(String parcelId, String direction) {
    }

    public static final class Snapshot {

        private final Map<String, Integer> bins;
        private final List<Item> queue;
        private final int processed;

        private Snapshot(Map<String, Integer> bins, List<Item> queue, int processed) {
            this.bins = bins;
            this.queue = queue;
            this.processed = processed;
        }
    }

    private final Map<String, Integer> bins = new LinkedHashMap<>();
    private final Deque<Item> queue = new ArrayDeque<>();
    private int processed;

    public synchronized void configure(String... directions) {
        bins.clear();
        for (String direction : directions) {
            bins.put(direction, 0);
        }
        Log.log("Sorter", "Configured: " + describe());
    }

    public synchronized void enqueue(String parcelId, String direction) {
        queue.add(new Item(parcelId, direction));
        Log.log("Sorter", "Parcel " + parcelId + " queued for " + direction);
    }

    public synchronized void processNext() {
        Item item = queue.poll();
        if (item == null) {
            Log.log("Sorter", "Queue is empty");
            return;
        }
        bins.merge(item.direction(), 1, Integer::sum);
        processed++;
        Log.log("Sorter", "Parcel " + item.parcelId() + " sorted into bin " + item.direction());
    }

    public synchronized void crash() {
        bins.clear();
        queue.clear();
        processed = 0;
        Log.log("Sorter", "Power failure, state lost: " + describe());
    }

    public synchronized Snapshot save() {
        return new Snapshot(new LinkedHashMap<>(bins), new ArrayList<>(queue), processed);
    }

    public synchronized void restore(Snapshot snapshot) {
        bins.clear();
        bins.putAll(snapshot.bins);
        queue.clear();
        queue.addAll(snapshot.queue);
        processed = snapshot.processed;
        Log.log("Sorter", "State restored: " + describe());
    }

    public synchronized String describe() {
        List<String> waiting = new ArrayList<>();
        for (Item item : queue) {
            waiting.add(item.parcelId());
        }
        return "Sorter{bins=" + bins + ", processed=" + processed + ", queue=" + waiting + "}";
    }
}
