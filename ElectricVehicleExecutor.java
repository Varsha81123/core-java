class ElectricVehicleExecutor{

    public static void main(String[] args){

        System.out.println("Start of main");

        ElectricVehicle ev = new ElectricVehicle();
        ev.vehicleId = 1;
        ev.vehicleName = "Tata Nexon EV";

        Battery battery = new Battery();
        battery.capacity = 40;
        battery.batteryType = "Lithium-ion";

        ev.battery = battery;

        ev.getVehicleDetails();

        System.out.println("End of main");
    }
}