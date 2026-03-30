class Light {

String type;
String color;
String brand;
String powerSource;
String roomType;
String style;
String material;
String switchType;
boolean rechargeable;
double wattage;

Light(){
System.out.println("Default Constructor Invoked");
}

Light(String type, String color, String brand, String powerSource, String roomType,
      String style, String material, String switchType, boolean rechargeable, double wattage){

this.type = type;
this.color = color;
this.brand = brand;
this.powerSource = powerSource;
this.roomType = roomType;
this.style = style;
this.material = material;
this.switchType = switchType;
this.rechargeable = rechargeable;
this.wattage = wattage;
}

public void displayDetails(){
System.out.println("Type: " + type);
System.out.println("Color: " + color);
System.out.println("Brand: " + brand);
System.out.println("Power Source: " + powerSource);
System.out.println("Room Type: " + roomType);
System.out.println("Style: " + style);
System.out.println("Material: " + material);
System.out.println("Switch Type: " + switchType);
System.out.println("Rechargeable: " + rechargeable);
System.out.println("Wattage: " + wattage);
}
}