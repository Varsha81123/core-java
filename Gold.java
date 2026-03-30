class Gold {

String itemType;
double weight;
int purity;
String design;
double makingCharges;
boolean isHallmarked;
double price;

Gold(){
System.out.println("Default Constructor Invoked");
}

Gold(String itemType, double weight, int purity, String design, double makingCharges, boolean isHallmarked, double price){
this.itemType = itemType;
this.weight = weight;
this.purity = purity;
this.design = design;
this.makingCharges = makingCharges;
this.isHallmarked = isHallmarked;
this.price = price;
}

public void displayDetails(){
System.out.println(itemType);
System.out.println(weight);
System.out.println(purity);
System.out.println(design);
System.out.println(makingCharges);
System.out.println(isHallmarked);
System.out.println(price);
}
}