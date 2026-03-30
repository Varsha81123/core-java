class Flower {

String name;
String color;
String type;
String fragrance;
double pricePerStem;
boolean isSeasonal;
String bloomingSeason;

Flower(){
System.out.println("Default Constructor Invoked");
}

Flower(String name, String color, String type, String fragrance, double pricePerStem, boolean isSeasonal, String bloomingSeason){
this.name = name;
this.color = color;
this.type = type;
this.fragrance = fragrance;
this.pricePerStem = pricePerStem;
this.isSeasonal = isSeasonal;
this.bloomingSeason = bloomingSeason;
}

public void displayDetails(){
System.out.println(name);
System.out.println(color);
System.out.println(type);
System.out.println(fragrance);
System.out.println(pricePerStem);
System.out.println(isSeasonal);
System.out.println(bloomingSeason);
}
}