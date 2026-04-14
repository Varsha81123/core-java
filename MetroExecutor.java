class MetroExecutor{

public static void main(String[] args){

        System.out.println("Start of main");

        Metro metro = new Metro();
        metro.metroId = 1;
        metro.metroName = "Namma Metro";

        Station station = new Station();
        station.stationId = 201;
        station.stationName = "Majestic";

        Platform platform = new Platform();
        platform.platformNumber = 1;
        platform.platformType = "Underground";

        station.platform = platform;
        metro.station = station;

        metro.getMetroDetails();

        System.out.println("End of main");
  }
}