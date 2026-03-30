class Fan{
int fanID;
String brand;
String color;
double price;
String type;
Capacitor capacitor;

public void getFanDetails(){
System.out.println("Fan ID:"+fanID);
System.out.println("Brand:"+brand);
System.out.println("Color:"+color);
System.out.println("Price:"+price);
System.out.println("Type:"+type);
capacitor.getCapacitorDetails();
}
}