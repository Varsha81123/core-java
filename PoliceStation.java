class PoliceStation{

int stationId;
String stationName;

Section section;

  public void getPoliceStationDetails(){
	System.out.println("Start of getPoliceStationDetails");
    System.out.println("Station ID: " + stationId);
    System.out.println("Station Name: " + stationName);
	section.getSectionDetails();
	System.out.println("End of getPoliceStationDetails");
  }
}