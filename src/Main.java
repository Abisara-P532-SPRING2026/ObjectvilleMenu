import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        PancakeHouseMenu pancakeHouseMenu = new PancakeHouseMenu();
        DinerMenu dinerMenu = new DinerMenu();

        System.out.println(" Combined Menu ");
        MenuItem[] pancakeItems = pancakeHouseMenu.getItems();
        for (int i = 0; i < pancakeItems.length; i++) {
            printItem(pancakeItems[i]);
        }
        ArrayList<MenuItem> dinerItems = dinerMenu.getItems();
        for (int i = 0; i < dinerItems.size(); i++) {
            printItem(dinerItems.get(i));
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
