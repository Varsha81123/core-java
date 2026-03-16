public class InventoryCheck {

    public static void validate() {
        System.out.println("Inventory check validates item availability");
        WareHouse.fetchFromAisle();
    }
}