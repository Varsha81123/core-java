class Mobile{
int mobileID;
String brand;
String model;
double price;
String color;
Sim sim;

public void getMobileDetails(){
System.out.println("Mobile ID:"+mobileID);
System.out.println("Brand:"+brand);
System.out.println("Model:"+model);
System.out.println("Price:"+price);
System.out.println("Color:"+color);
sim.getSimDetails();
}
}
