class UBCity{
static String shopNames[]={ "Louis Vuitton", "Gucci", "Rolex", "Cartier",
 "Farzi Café", "Badmaash", "Shiro", "Toscano", "Café Noir", "Sanchez" };
public static void getShopNames(){
System.out.println("Invoking method getShopNames");
for(String shopName:shopNames){
System.out.println(shopName);
}
System.out.println("End of getShopNames");
}

}