import java.util.ArrayList;
import java.util.List;

public final class SnapshotArray {
    private static final class Entry {
        final int snapshotId;
        int value;

        Entry(int snapshotId, int value) {
            this.snapshotId = snapshotId;
            this.value = value;
        }
    }

    private final List<ArrayList<Entry>> histories;
    private int nextSnapshotId;

    public SnapshotArray(int length) {
        histories = new ArrayList<>(length);
        for (int i = 0; i < length; i++) histories.add(new ArrayList<>());
    }

    public void set(int index, int value) {
        ArrayList<Entry> history = histories.get(index);
        Entry last = history.isEmpty() ? null : history.get(history.size() - 1);
        if (last != null && last.snapshotId == nextSnapshotId) {
            last.value = value;
        } else if (value != (last == null ? 0 : last.value)) {
            history.add(new Entry(nextSnapshotId, value));
        }
    }

    public int snap() {
        int id = nextSnapshotId;
        nextSnapshotId = Math.incrementExact(id);
        return id;
    }

    public int get(int index, int snapshotId) {
        if (snapshotId < 0 || snapshotId >= nextSnapshotId) {
            throw new IllegalArgumentException("Snapshot ID must refer to a completed snapshot");
        }
        ArrayList<Entry> history = histories.get(index);
        int low = 0;
        int high = history.size();
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (history.get(mid).snapshotId <= snapshotId) low = mid + 1;
            else high = mid;
        }
        return low == 0 ? 0 : history.get(low - 1).value;
    }

    public static void main(String[] args) {
        SnapshotArray array = new SnapshotArray(2);
        array.set(0, 5);
        int first = array.snap();
        array.set(0, 7);
        array.set(0, 9);
        int second = array.snap();
        System.out.println(array.get(0, first));
        System.out.println(array.get(0, second));
        System.out.println(array.get(1, second));
    }
}
