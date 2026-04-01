import java.util.Iterator;
import java.util.NoSuchElementException;

public class PancakeHouseMenuIterator implements Iterator<MenuItem> {
    private final MenuItem[] items;
    private int position;

    public PancakeHouseMenuIterator(MenuItem[] items) {
        this.items = items;
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < items.length && items[position] != null;
    }

    @Override
    public MenuItem next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return items[position++];
    }
}
