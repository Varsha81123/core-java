class Cafe
{
static String amrut="Amrut Tea";
static String ginger="Ginger Tea";
static String elachi="Elachi Tea";
static String green="Green Tea";
static String black="Black Tea";
static String masala="Masala Tea";
static String teaNames[]={amrut,ginger,elachi,green,black,masala};


static String esp="Espresso";
static String lat="Latte";
static String cap="Cappuccino";
static String ame="Americano";
static String moc="Mocha";
static String fla="Mocha";
static String mac="Macchiato";
static String cor="Cortado";
static String ris="Ristretto";
static String lun="Lungo";
static String dop="Doppio";
static String red="Red Eye";
static String bla="Black Eye";
static String iri="Irish Coffee";
static String col="Cold Brew";

static String coffeeNames[]={esp,lat,cap,ame,moc,fla,mac,cor,ris,lun,dop,red,bla,iri,col};

static String pot="Potato chips";
static String pop="Popcorn";
static String pre="Pretzels";
static String mix="Mixed nuts";
static String ore="Oreo cookies";
static String che="Cheese crackers";
static String tra="Trail mix";
static String cho="Chocolate bar";
static String bee="Beef jerky";
static String gra="Granola";
static String bar="bars";
static String kal="Kale chips";
static String hum="Hummus";
static String roa="Roasted chickpeas";
static String dri="Dried mango";
static String fru="Fruit snacks";
 
static String snackNames[]={pot,pop,pre,mix,ore,che,tra,cho,bee,gra,bar,kal,hum,roa,dri,fru};

public static void main(String[] args)
{
String cafeName="Cringe Cafe";
System.out.println("The Cafe Name is " +cafeName);
getTeaNames();
getCoffeeNames();
getSnackNames();
}

static void getTeaNames(){
System.out.println("The different Tea available are:");
for (String teaName:teaNames)
				   {
				   System.out.println(teaName);
				   }
}			   
	

static void getCoffeeNames(){			   
System.out.println("The different types of coffee available are\n");

				   for(String coffeeName:coffeeNames)
				   {
					   System.out.println(coffeeName);
				   }
}
static void getSnackNames(){
System.out.println("The different types of snacks available are\n");

				   
				   for(String snackName:snackNames)
				   {
					   System.out.println(snackName);
			
			       }
}		
}
