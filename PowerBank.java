class PowerBank {

String brand;
String model;
int capacity;
int ports;
boolean supportsFastCharging;
String batteryType;
double price;

PowerBank(){
System.out.println("Default Constructor Invoked");
}

PowerBank(String brand, String model, int capacity, int ports,
          boolean supportsFastCharging, String batteryType, double price){

this.brand = brand;
this.model = model;
this.capacity = capacity;
this.ports = ports;
this.supportsFastCharging = supportsFastCharging;
this.batteryType = batteryType;
this.price = price;
}

public void displayDetails(){
System.out.println("Brand: " + brand);
System.out.println("Model: " + model);
System.out.println("Capacity: " + capacity);
System.out.println("Ports: " + ports);
System.out.println("Fast Charging: " + supportsFastCharging);
System.out.println("Battery Type: " + batteryType);
System.out.println("Price: " + price);
}
}