class RailwayStation{
int stationID;
String stationName;
String location;
int numberOfPlatforms;
String zone;
Platform platform;

public void getStationDetails(){
System.out.println("Station ID:"+stationID);
System.out.println("Station Name:"+stationName);
System.out.println("Location:"+location);
System.out.println("Number Of Platforms:"+numberOfPlatforms);
System.out.println("Zone:"+zone);
platform.getPlatformDetails();
}
}
