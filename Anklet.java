class Anklet {

String materialType;
String designType;
String color;
String brand;
String style;
String occasion;
String gender;
String closureType;
boolean adjustable;
double weight;

Anklet(){
System.out.println("Default Constructor Invoked");
}

Anklet(String materialType, String designType, String color, String brand, String style, String occasion, String gender, String closureType, boolean adjustable, double weight){
this.materialType = materialType;
this.designType = designType;
this.color = color;
this.brand = brand;
this.style = style;
this.occasion = occasion;
this.gender = gender;
this.closureType = closureType;
this.adjustable = adjustable;
this.weight = weight;
}

public void displayDetails(){
System.out.println(materialType);
System.out.println(designType);
System.out.println(color);
System.out.println(brand);
System.out.println(style);
System.out.println(occasion);
System.out.println(gender);
System.out.println(closureType);
System.out.println(adjustable);
System.out.println(weight);
}
}