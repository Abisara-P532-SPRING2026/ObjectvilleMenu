import java.util.Iterator;

public class Waitress {
    private final MenuComponent allMenus;

    public Waitress(MenuComponent allMenus) {
        this.allMenus = allMenus;
    }

    public void printMenu() {
        allMenus.print();
    }


    public void printVegetarianMenu2() {
        System.out.println("\nVEGETARIAN MENU");
        System.out.println("---------------------");

        Iterator<MenuComponent> iterator = new CompositeIterator(allMenus.createIterator());
        while (iterator.hasNext()) {
            MenuComponent component = iterator.next();
            try {
                if (component.isVegetarian()) {
                    component.print();
                }
            } catch (UnsupportedOperationException ignored) {
                // Not a MenuItem; skip.
            }
        }
    }
}
