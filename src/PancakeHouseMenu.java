import java.util.Iterator;

public class PancakeHouseMenu implements Menu {
    private static final int MAX_ITEMS = 4;
    private final MenuItem[] items;

    public PancakeHouseMenu() {
        items = new MenuItem[MAX_ITEMS];
        items[0] = new MenuItem(
                "K&B's Pancake Breakfast",
                "Pancakes with scrambled eggs and toast",
                true,
                2.99);
        items[1] = new MenuItem(
                "Regular Pancake Breakfast",
                "Pancakes with fried eggs, sausage",
                false,
                2.99);
        items[2] = new MenuItem(
                "Blueberry Pancakes",
                "Pancakes with fresh blueberries and syrup",
                true,
                3.49);
        items[3] = new MenuItem(
                "Waffles",
                "Waffles with blueberries or strawberries",
                true,
                3.59);
    }

    @Override
    public Iterator<MenuItem> createIterator() {
        return new PancakeHouseMenuIterator(items);
    }
}
