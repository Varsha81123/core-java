class Vase {

String brand;
String material;
String shape;
String color;
double height;
boolean isHandmade;
double price;

Vase(){
System.out.println("Default Constructor Invoked");
}

Vase(String brand, String material, String shape, String color, double height, boolean isHandmade, double price){
this.brand = brand;
this.material = material;
this.shape = shape;
this.color = color;
this.height = height;
this.isHandmade = isHandmade;
this.price = price;
}

public void displayDetails(){
System.out.println(brand);
System.out.println(material);
System.out.println(shape);
System.out.println(color);
System.out.println(height);
System.out.println(isHandmade);
System.out.println(price);
}
}