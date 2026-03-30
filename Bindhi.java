class Bindhi{

String color;
String shape;
String size;
String material;
String pattern;
String design;
String occasion;
double price;

Bindhi(){
System.out.println("Default Constructor Invoked");
}

Bindhi(String color, String shape, String size, String material, String pattern, String design, String occasion, double price){
this.color = color;
this.shape = shape;
this.size = size;
this.material = material;
this.pattern = pattern;
this.design = design;
this.occasion = occasion;
this.price = price;
}

public void displayDetails(){
System.out.println(color);
System.out.println(shape);
System.out.println(size);
System.out.println(material);
System.out.println(pattern);
System.out.println(design);
System.out.println(occasion);
System.out.println(price);
}
}