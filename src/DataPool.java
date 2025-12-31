import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public interface DataPool<T> {
    void add(T item);
    boolean remove(T item);
    List<T> getAll();
    List<T> search(Predicate<T> predicate);
    List<T> sorted(Comparator<T> comparator);
}
