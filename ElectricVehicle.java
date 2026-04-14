class ElectricVehicle{

int vehicleId;
String vehicleName;

Battery battery;

  public void getVehicleDetails(){

        System.out.println("Start of getVehicleDetails");
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Vehicle Name: " + vehicleName);
		battery.getBatteryDetails();
		System.out.println("End of getVehicleDetails");
  }
}