import java.util.ArrayList;
import java.util.Iterator;

public class DinerMenu implements Menu {
    private final ArrayList<MenuItem> items;

    public DinerMenu() {
        items = new ArrayList<>();
        items.add(new MenuItem(
                "Vegetarian BLT",
                "(Fakin' bacon with lettuce & tomato on whole wheat)",
                true,
                2.99));
        items.add(new MenuItem(
                "BLT",
                "Bacon with lettuce & tomato",
                false,
                3.29));
        items.add(new MenuItem(
                "Soup of the Day",
                "Served with potato salad",
                false,
                3.05));
        items.add(new MenuItem(
                "Hot Dog",
                "With sauerkraut and cheese",
                false,
                3.15));
        items.add(new MenuItem(
                "Steamed Veggies and Brown Rice",
                "Healthy vegetable mix",
                true,
                4.25));
    }

    @Override
    public Iterator<MenuItem> createIterator() {
        return new AlternatingDinerMenuIterator(items);
    }
}
