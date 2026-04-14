class Station{

int stationId;
String stationName;

Platform platform;

    public void getStationDetails() {

        System.out.println("Start of getStationDetails");
        System.out.println("Station ID: " + stationId);
        System.out.println("Station Name: " + stationName);

        platform.getPlatformDetails();

        System.out.println("End of getStationDetails");
}
}