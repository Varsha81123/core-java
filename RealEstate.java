class RealEstate{
int realEstateID;
String companyName;
String city;
String contactNumber;
String serviceType;
Property property;

public void getRealEstateDetails(){
System.out.println("RealEstate ID:"+realEstateID);
System.out.println("Company Name:"+companyName);
System.out.println("City:"+city);
System.out.println("Contact Number:"+contactNumber);
System.out.println("Service Type:"+serviceType);
property.getPropertyDetails();
}
}