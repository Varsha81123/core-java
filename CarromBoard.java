class CarromBoard{

String brand;
String material;
String theme;
String genre;
int numberOfPlayers;
boolean areBatteriesRequired;
boolean isAssemblyRequired;
String operationMode;
String colour;
int unitCount;

CarromBoard(){
System.out.println("Default Constructor Invoked");
}

CarromBoard(String brand, String material, String theme, String genre, int numberOfPlayers, boolean areBatteriesRequired, boolean isAssemblyRequired, String operationMode, String colour, int unitCount){
this.brand = brand;
this.material = material;
this.theme = theme;
this.genre = genre;
this.numberOfPlayers = numberOfPlayers;
this.areBatteriesRequired = areBatteriesRequired;
this.isAssemblyRequired = isAssemblyRequired;
this.operationMode = operationMode;
this.colour = colour;
this.unitCount = unitCount;
}

public void displayDetails(){
System.out.println(brand);
System.out.println(material);
System.out.println(theme);
System.out.println(genre);
System.out.println(numberOfPlayers);
System.out.println(areBatteriesRequired);
System.out.println(isAssemblyRequired);
System.out.println(operationMode);
System.out.println(colour);
System.out.println(unitCount);
}
}