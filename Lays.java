class Lays
{
public static void main(String[] args)
{
String laysName="Lay's American Style Cream and Onion";

String pot="Potatoes";
String edi="Edible Vegetable Oil (Palmolein, Rice Bran Oil)";
String sea="Seasoning";
String sug= "Sugar";
String iod="Iodized Salt";
String mil="Milk Solids";
String spi="Spices and Condiments";
String mal="Maltodextrin";
String fla="Flavour (Natural and Nature Identical Flavouring Substances)";
String che="Cheese Powder";
String hyd="Hydrolysed Vegetable Protein";
String enh="Flavour Enhancers (627, 631)";
String pow="Edible Vegetable Oil (Palm, Coconut)";
String pro="Anticaking Agent (551)";

String ingredients[]={pot,edi,sea,sug,iod,mil,spi,mal,fla,che,hyd,enh,pow,pro};
 System.out.println(laysName);
 
 for(String ingredient:ingredients)
 {
	 System.out.println(ingredient);
 }
 
 /*System.out.println(
 ingredients[0]+"\n"+
 ingredients[1]+"\n"+
 ingredients[2]+"\n"+
 ingredients[3]+"\n"+
 ingredients[4]+"\n"+
 ingredients[5]+"\n"+
 ingredients[6]+"\n"+
 ingredients[7]+"\n"+
 ingredients[8]+"\n"+
 ingredients[9]+"\n"+
 ingredients[10]+"\n"+
 ingredients[11]+"\n"+
 ingredients[12]+"\n"+
 ingredients[13]+"\n");*/
 }
 }
 