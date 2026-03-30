class SwitchBox {

String brand;
String color;
String material;
int numberOfSwitches;
boolean hasIndicator;
double price;
String type;
int warranty;

SwitchBox(){
System.out.println("Default Constructor Invoked");
}

SwitchBox(String brand, String color, String material, int numberOfSwitches, boolean hasIndicator, double price, String type, int warranty){
this.brand = brand;
this.color = color;
this.material = material;
this.numberOfSwitches = numberOfSwitches;
this.hasIndicator = hasIndicator;
this.price = price;
this.type = type;
this.warranty = warranty;
}

public void displayDetails(){
System.out.println(brand);
System.out.println(color);
System.out.println(material);
System.out.println(numberOfSwitches);
System.out.println(hasIndicator);
System.out.println(price);
System.out.println(type);
System.out.println(warranty);
}
}