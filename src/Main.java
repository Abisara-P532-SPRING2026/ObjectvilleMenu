import java.util.Iterator;

public class Main {

    public static void main(String[] args) {
        Menu pancakeHouseMenu = new PancakeHouseMenu();
        Menu dinerMenu = new DinerMenu();

        System.out.println("======== Menu ========");
        Iterator<MenuItem> pancakeIt = pancakeHouseMenu.createIterator();
        while (pancakeIt.hasNext()) {
            printItem(pancakeIt.next());
        }
        Iterator<MenuItem> dinerIt = dinerMenu.createIterator();
        while (dinerIt.hasNext()) {
            printItem(dinerIt.next());
        }
    }

    private static void printItem(MenuItem item) {
        System.out.println("  Name:        " + item.getName());
        System.out.println("  Price:       $" + String.format("%.2f", item.getPrice()));
        System.out.println("  Description: " + item.getDescription());
        System.out.println("  Vegetarian:  " + (item.isVegetarian() ? "Yes" : "No"));
        System.out.println();
    }
}
