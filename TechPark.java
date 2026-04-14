class TechPark{

int techParkId;
String techParkName;

Building building;

  public void getTechParkDetails(){
	System.out.println("Start of getTechParkDetails");
    System.out.println("TechPark ID: " + techParkId);
    System.out.println("TechPark Name: " + techParkName);
	building.getBuildingDetails();
	System.out.println("End of getTechParkDetails");
  }
}