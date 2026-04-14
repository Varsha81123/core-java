class Battery{

int capacity;
String batteryType;

  public void getBatteryDetails(){
	    System.out.println("Start of getBatteryDetails");
        System.out.println("Capacity: " + capacity + " kWh");
        System.out.println("Battery Type: " + batteryType);
        System.out.println("End of getBatteryDetails");
  }
}