class LipStick {

String brand;
String color;
String itemForm;
String finishType;
boolean isTransferable;
int itemWeight;
int netQuantity;
String countryOfOrigin;

LipStick(){
System.out.println("Default Constructor Invoked");
}

LipStick(String brand, String color, String itemForm, String finishType,
         boolean isTransferable, int itemWeight, int netQuantity, String countryOfOrigin){

this.brand = brand;
this.color = color;
this.itemForm = itemForm;
this.finishType = finishType;
this.isTransferable = isTransferable;
this.itemWeight = itemWeight;
this.netQuantity = netQuantity;
this.countryOfOrigin = countryOfOrigin;
}

public void displayDetails(){
System.out.println("Brand: " + brand);
System.out.println("Color: " + color);
System.out.println("Item Form: " + itemForm);
System.out.println("Finish Type: " + finishType);
System.out.println("Transferable: " + isTransferable);
System.out.println("Item Weight: " + itemWeight);
System.out.println("Net Quantity: " + netQuantity);
System.out.println("Country Of Origin: " + countryOfOrigin);
}
}