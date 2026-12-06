package task1;

public abstract class Sorter implements Comparable<Sorter> {
    public abstract String name();

    public abstract int[] sort(int[] values);

    @Override
    public int compareTo(Sorter other) {
        return name().compareTo(other.name());
    }
}
