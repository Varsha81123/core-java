class TechParkExecutor{

public static void main(String[] args){

        System.out.println("Start of main");

        TechPark techPark = new TechPark();
        techPark.techParkId = 1;
        techPark.techParkName = "Electronic City Tech Park";

        Building building = new Building();
        building.buildingId = 101;
        building.buildingName = "Tower A";

        techPark.building = building;

        techPark.getTechParkDetails();

        System.out.println("End of main");
  }
}