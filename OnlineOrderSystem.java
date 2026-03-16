public class OnlineOrderSystem {

    public static void takeOrder() {
        System.out.println("Order system takes the customer order");
        InventoryCheck.validate();
    }
}