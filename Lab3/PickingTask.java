package delivery;

public final class PickingTask {
    private final Picker picker;
    private final long start, end;

    PickingTask(Picker picker, long start, long end) {
        this.picker = picker;
        this.start = start;
        this.end = end;
    }

    public Picker getPicker() { return picker; }
    public long getStart() { return start; }
    public long getEnd() { return end; }
}
