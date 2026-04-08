import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class AlternatingDinerMenuIterator implements Iterator<MenuItem> {
    private final ArrayList<MenuItem> items;
    private int position;

    public AlternatingDinerMenuIterator(ArrayList<MenuItem> items) {
        this.items = items;
        this.position = startsAtEvenIndex(LocalDate.now().getDayOfWeek()) ? 0 : 1;
    }

    private boolean startsAtEvenIndex(DayOfWeek day) {
        return day == DayOfWeek.MONDAY
                || day == DayOfWeek.WEDNESDAY
                || day == DayOfWeek.FRIDAY
                || day == DayOfWeek.SUNDAY;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public MenuItem next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        MenuItem item = items.get(position);
        position += 2;
        return item;
    }
}
