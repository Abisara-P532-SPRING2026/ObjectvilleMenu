public class Main {

    public static void main(String[] args) {
        Menu pancakeHouseMenu = new PancakeHouseMenu();
        Menu dinerMenu = new DinerMenu();
        Menu cafeMenu = new CafeMenu();

        Waitress waitress = new Waitress(new Menu[]{pancakeHouseMenu, dinerMenu, cafeMenu});
        waitress.printMenu();
    }
}
