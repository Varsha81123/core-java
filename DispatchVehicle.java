public class DispatchVehicle {

    public static void outOfDelivery() {
        System.out.println("Dispatch vehicle goes out for delivery");
        DeliveryAgent.reachDoorStep();
    }
}