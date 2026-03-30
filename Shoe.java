class Shoe {

String brand;
String material;
String closureType;
String heelType;
double price;
String style;
int quantity;
String weight;

Shoe(){
System.out.println("Default Constructor Invoked");
}

Shoe(String brand, String material, String closureType, String heelType,
     double price, String style, int quantity, String weight){

this.brand = brand;
this.material = material;
this.closureType = closureType;
this.heelType = heelType;
this.price = price;
this.style = style;
this.quantity = quantity;
this.weight = weight;
}

public void displayDetails(){
System.out.println("Brand: " + brand);
System.out.println("Material: " + material);
System.out.println("Closure Type: " + closureType);
System.out.println("Heel Type: " + heelType);
System.out.println("Price: " + price);
System.out.println("Style: " + style);
System.out.println("Quantity: " + quantity);
System.out.println("Weight: " + weight);
}
}