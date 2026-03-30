class Mascara {

String brand;
String type;
String color;
boolean isWaterproof;
boolean isSmudgeProof;
boolean isLongLasting;
double price;

Mascara(){
System.out.println("Default Constructor Invoked");
}

Mascara(String brand, String type, String color,
        boolean isWaterproof, boolean isSmudgeProof,
        boolean isLongLasting, double price){

this.brand = brand;
this.type = type;
this.color = color;
this.isWaterproof = isWaterproof;
this.isSmudgeProof = isSmudgeProof;
this.isLongLasting = isLongLasting;
this.price = price;
}

public void displayDetails(){
System.out.println("Brand: " + brand);
System.out.println("Type: " + type);
System.out.println("Color: " + color);
System.out.println("Waterproof: " + isWaterproof);
System.out.println("Smudge Proof: " + isSmudgeProof);
System.out.println("Long Lasting: " + isLongLasting);
System.out.println("Price: " + price);
}
}