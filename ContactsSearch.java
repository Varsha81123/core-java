class ContactsSearch{
public static long searchContactNumber(String name){
System.out.println("searchContactNumber invoked");

switch(name){
case "Aarav":return 8976545688L;
case "Bhavya":return 99988445566L;
case "Chand":return 776655443322L;
case "Dad":return 9986364608L;
case "Mom":return 9380596631L;
default:System.out.println("No match found");
return 0;
}
}
}