class PoliceStationExecutor{

    public static void main(String[] args){

        System.out.println("Start of main");

        PoliceStation station = new PoliceStation();
        station.stationId = 10;
        station.stationName = "Central Police Station";

        Section section = new Section();
        section.sectionId = 101;
        section.sectionName = "Crime Section";

        station.section = section;

        station.getPoliceStationDetails();

        System.out.println("End of main");
  }
}