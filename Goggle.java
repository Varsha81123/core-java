class Goggle {

String brand;
String frameColor;
String lensColor;
String frameMaterial;
String lensType;
String shape;
double price;
int quantity;

Goggle(){
System.out.println("Default Constructor Invoked");
}

Goggle(String brand, String frameColor, String lensColor, String frameMaterial, String lensType, String shape, double price, int quantity){
this.brand = brand;
this.frameColor = frameColor;
this.lensColor = lensColor;
this.frameMaterial = frameMaterial;
this.lensType = lensType;
this.shape = shape;
this.price = price;
this.quantity = quantity;
}

public void displayDetails(){
System.out.println(brand);
System.out.println(frameColor);
System.out.println(lensColor);
System.out.println(frameMaterial);
System.out.println(lensType);
System.out.println(shape);
System.out.println(price);
System.out.println(quantity);
}
}