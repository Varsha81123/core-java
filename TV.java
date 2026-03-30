class TV{
int tvID;
String brand;
String screenType;
int screenSize;
double price;
Remote remote;

public void getTVDetails(){
System.out.println("TV ID:"+tvID);
System.out.println("Brand:"+brand);
System.out.println("Screen Type:"+screenType);
System.out.println("Screen Size:"+screenSize);
System.out.println("Price:"+price);
remote.getRemoteDetails();
}
}