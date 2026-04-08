import java.util.Iterator;

public class Waitress {
    private final Menu[] menus;

    public Waitress(Menu[] menus) {
        this.menus = menus;
    }

    public void printMenu() {
        System.out.println("======== Combined Menu ========");
        for (int i = 0; i < menus.length; i++) {
            printMenu(menus[i].createIterator());
        }
    }

    private void printMenu(Iterator<MenuItem> iterator) {
        while (iterator.hasNext()) {
            MenuItem item = iterator.next();
            System.out.println("  Name:        " + item.getName());
            System.out.println("  Price:       $" + String.format("%.2f", item.getPrice()));
            System.out.println("  Description: " + item.getDescription());
            System.out.println("  Vegetarian:  " + (item.isVegetarian() ? "Yes" : "No"));
            System.out.println();
        }
    }
}
