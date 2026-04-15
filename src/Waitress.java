import java.util.List;

public class Waitress {
    private final MenuComponent allMenus;

    public Waitress(MenuComponent allMenus) {
        this.allMenus = allMenus;
    }

    public void printMenu() {
        allMenus.print();
    }

    public void printVegetarianMenu() {
        System.out.println("\nVEGETARIAN MENU");
        System.out.println("---------------------");
        printVegetarianItems(allMenus);
    }

    private void printVegetarianItems(MenuComponent component) {
        try {
            List<MenuComponent> children = component.getChildren();
            for (MenuComponent child : children) {
                printVegetarianItems(child);
            }
        } catch (UnsupportedOperationException notComposite) {
            try {
                if (component.isVegetarian()) {
                    component.print();
                }
            } catch (UnsupportedOperationException ignored) {
                // Not a menu item; skip for vegetarian-only output.
            }
        }
    }
}
