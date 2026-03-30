class StudyTable {

String materialType;
String color;
String brand;
String shape;
String storageType;
String usage;
String roomType;
String finishType;
boolean foldable;
double price;

StudyTable(){
System.out.println("Default Constructor Invoked");
}

StudyTable(String materialType, String color, String brand, String shape,
           String storageType, String usage, String roomType,
           String finishType, boolean foldable, double price){

this.materialType = materialType;
this.color = color;
this.brand = brand;
this.shape = shape;
this.storageType = storageType;
this.usage = usage;
this.roomType = roomType;
this.finishType = finishType;
this.foldable = foldable;
this.price = price;
}

public void displayDetails(){
System.out.println("Material Type: " + materialType);
System.out.println("Color: " + color);
System.out.println("Brand: " + brand);
System.out.println("Shape: " + shape);
System.out.println("Storage Type: " + storageType);
System.out.println("Usage: " + usage);
System.out.println("Room Type: " + roomType);
System.out.println("Finish Type: " + finishType);
System.out.println("Foldable: " + foldable);
System.out.println("Price: " + price);
}
}