import java.util.Iterator;
import java.util.NoSuchElementException;

public class NullIterator implements Iterator<MenuComponent> {

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public MenuComponent next() {
        throw new NoSuchElementException();
    }
}
