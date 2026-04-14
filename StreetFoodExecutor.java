class StreetFoodExecutor{

    public static void main(String[] args){

        System.out.println("Start of main");

        StreetFood streetFood = new StreetFood();
        streetFood.streetFoodId = 1;
        streetFood.locationName = "VV Puram Food Street";

        Stall stall = new Stall();
        stall.stallNumber = 10;
        stall.foodType = "Chaat";

        streetFood.stall = stall;

        streetFood.getStreetFoodDetails();

        System.out.println("End of main");
  }
}