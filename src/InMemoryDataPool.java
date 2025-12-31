import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class InMemoryDataPool<T> implements DataPool<T> {
    private final List<T> items = new ArrayList<>();

    @Override
    public void add(T item) {
        if (item == null) throw new IllegalArgumentException("Item cannot be null");
        items.add(item);
    }

    @Override
    public boolean remove(T item) {
        return items.remove(item);
    }

    @Override
    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    @Override
    public List<T> search(Predicate<T> predicate) {
        if (predicate == null) throw new IllegalArgumentException("Predicate cannot be null");
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (predicate.test(item)) result.add(item);
        }
        return result;
    }

    @Override
    public List<T> sorted(Comparator<T> comparator) {
        if (comparator == null) throw new IllegalArgumentException("Comparator cannot be null");
        List<T> copy = new ArrayList<>(items);
        copy.sort(comparator);
        return copy;
    }
}
