class StreetFood{

int streetFoodId;
String locationName;

Stall stall;

  public void getStreetFoodDetails(){
		System.out.println("Start of getStreetFoodDetails");
        System.out.println("StreetFood ID: " + streetFoodId);
        System.out.println("Location: " + locationName);
		stall.getStallDetails();
		System.out.println("End of getStreetFoodDetails");
    }
}