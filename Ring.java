class Ring {

String materialType;
String gemstoneType;
String ringSize;
String color;
String brand;
String style;
String occasion;
String gender;
String platingType;
double weight;

Ring(){
System.out.println("Default Constructor Invoked");
}

Ring(String materialType, String gemstoneType, String ringSize, String color,
     String brand, String style, String occasion, String gender,
     String platingType, double weight){

this.materialType = materialType;
this.gemstoneType = gemstoneType;
this.ringSize = ringSize;
this.color = color;
this.brand = brand;
this.style = style;
this.occasion = occasion;
this.gender = gender;
this.platingType = platingType;
this.weight = weight;
}

public void displayDetails(){
System.out.println("Material Type: " + materialType);
System.out.println("Gemstone Type: " + gemstoneType);
System.out.println("Ring Size: " + ringSize);
System.out.println("Color: " + color);
System.out.println("Brand: " + brand);
System.out.println("Style: " + style);
System.out.println("Occasion: " + occasion);
System.out.println("Gender: " + gender);
System.out.println("Plating Type: " + platingType);
System.out.println("Weight: " + weight);
}
}